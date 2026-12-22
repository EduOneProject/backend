package io.github.eduoneproject.eduone.business.kernel.appservice.impl;

import io.github.eduoneproject.eduone.business.kernel.appservice.StudentAppService;
import io.github.eduoneproject.eduone.business.kernel.appservice.UserAccountAppService;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ApplyUserAccountDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ApplyUserAccountResultDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.StudentRegisterDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.StudentRegisterResultDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.*;
import io.github.eduoneproject.eduone.business.kernel.config.BusinessDefaultExpireConfig;
import io.github.eduoneproject.eduone.business.kernel.config.BusinessDefaultRoleConfig;
import io.github.eduoneproject.eduone.common.consts.CommonExceptionCode;
import io.github.eduoneproject.eduone.common.exception.BasicRuntimeException;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthKeyType;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthType;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus;
import io.github.eduoneproject.eduone.query.contract.UserAccountQueryApi;
import io.github.eduoneproject.eduone.query.contract.view.PersonView;
import io.github.eduoneproject.eduone.query.contract.view.UserAuthView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * 学员业务类实现
 *
 * @author summerain0
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class StudentAppServiceImpl implements StudentAppService {
    private final UserAccountAppService userAccountAppService;
    private final UserAccountQueryApi userAccountQueryApi;
    private final BusinessDefaultRoleConfig businessDefaultRoleConfig;
    private final BusinessDefaultExpireConfig businessDefaultExpireConfig;
    private final PasswordEncoder passwordEncoder;

    /**
     * 学员注册
     *
     * @param dto 学员注册参数
     * @return 学员注册结果
     */
    @Override
    public StudentRegisterResultDto studentRegister(StudentRegisterDto dto) {
        validate(dto);

        // 获取学员默认角色
        String studentRoleId = businessDefaultRoleConfig.getStudent();
        if (StringUtils.isBlank(studentRoleId)) {
            throw new BasicRuntimeException("未配置学员默认角色，请联系管理员");
        }

        // 校验唯一性
        validateUnique(dto);

        // 创建用户账号并授予默认角色
        ApplyUserAccountDto applyUserAccountDto = buildApplyUserAccountDto(dto, studentRoleId);
        ApplyUserAccountResultDto applyUserAccountResult = userAccountAppService.applyUserAccount(applyUserAccountDto);

        StudentRegisterResultDto result = new StudentRegisterResultDto();
        result.setPersonId(applyUserAccountResult.getPersonId());
        result.setUserId(applyUserAccountResult.getUserId());
        result.setAccountId(applyUserAccountResult.getAccountId());
        log.info("学员注册成功，personId={}, userId={}, accountId={}",
                result.getPersonId(), result.getUserId(), result.getAccountId());
        return result;
    }

    /**
     * 校验学员注册参数
     *
     * @param dto 学员注册参数
     */
    private void validate(StudentRegisterDto dto) {
        if (dto == null) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "学员注册参数不能为空");
        }
        if (StringUtils.isBlank(dto.getRegisterChannel())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "注册渠道不能为空");
        }
        if (StringUtils.isBlank(dto.getAuthPassword())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "密码不能为空");
        }
        if (StringUtils.isBlank(dto.getIdCardType())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "证件类型不能为空");
        }
        if (StringUtils.isBlank(dto.getIdCard())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "证件号不能为空");
        }
        if (StringUtils.isBlank(dto.getName())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "姓名不能为空");
        }
    }

    /**
     * 校验唯一性
     * <p>校验证件类型+证件号、手机号、用户认证记录唯一</p>
     *
     * @param dto 学员注册参数
     */
    private void validateUnique(StudentRegisterDto dto) {
        // 校验证件类型+证件号唯一
        PersonView idCardPerson = userAccountQueryApi.getUniquePersonInfoByIdCard(dto.getIdCardType(), dto.getIdCard());
        if (idCardPerson != null) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_INVALID.getCode(), "证件类型和证件号已存在");
        }

        // 校验手机号唯一
        if (StringUtils.isNotBlank(dto.getPhone())) {
            PersonView phonePerson = userAccountQueryApi.getUniquePersonInfoByPhoneNumber(dto.getPhone());
            if (phonePerson != null) {
                throw new BasicRuntimeException(CommonExceptionCode.PARAM_INVALID.getCode(), "手机号已存在");
            }
        }

        // 校验用户认证记录唯一
        List<String> authKeyList = new ArrayList<>();
        if (StringUtils.isNotBlank(dto.getIdCard())) {
            authKeyList.add(dto.getIdCard());
        }
        if (StringUtils.isNotBlank(dto.getPhone())) {
            authKeyList.add(dto.getPhone());
        }
        for (String authKey : authKeyList) {
            UserAuthView userAuthView = userAccountQueryApi.getUniqueUserAuthInfo(authKey);
            if (userAuthView != null) {
                throw new BasicRuntimeException(
                        CommonExceptionCode.PARAM_INVALID.getCode(),
                        "认证记录已存在：" + authKey
                );
            }
        }
    }

    /**
     * 构建申请用户账号参数
     *
     * @param dto           学员注册参数
     * @param studentRoleId 学员默认角色ID
     * @return 申请用户账号参数
     */
    private ApplyUserAccountDto buildApplyUserAccountDto(StudentRegisterDto dto, String studentRoleId) {
        PersonInfoDto personInfo = new PersonInfoDto();
        personInfo.setRealName(dto.getName());
        personInfo.setNickName(dto.getName());
        personInfo.setIdCardType(dto.getIdCardType());
        personInfo.setIdCard(dto.getIdCard());
        personInfo.setGender(dto.getGender());
        personInfo.setPhoneNumber(dto.getPhone());

        UserInfoDto userInfo = new UserInfoDto();
        userInfo.setUserName(dto.getName());
        userInfo.setStatus(UserStatus.ACTIVE.getCode());

        AccountInfoDto accountInfo = new AccountInfoDto();
        accountInfo.setChannel(dto.getRegisterChannel());
        accountInfo.setStatus(AccountStatus.ACTIVE.getCode());
        accountInfo.setExpireTime(businessDefaultExpireConfig.getAccount());

        String encodedPassword = passwordEncoder.encode(dto.getAuthPassword());
        List<UserAuthInfoDto> userAuthInfoList = new ArrayList<>();
        // 证件号认证记录
        if (StringUtils.isNotBlank(dto.getIdCard())) {
            userAuthInfoList.add(buildUserAuthInfo(dto.getIdCard(), UserAuthKeyType.ID_CARD.getCode(), encodedPassword));
        }
        // 手机号认证记录
        if (StringUtils.isNotBlank(dto.getPhone())) {
            userAuthInfoList.add(buildUserAuthInfo(dto.getPhone(), UserAuthKeyType.PHONE.getCode(), encodedPassword));
        }

        AccountRoleInfoDto accountRoleInfo = new AccountRoleInfoDto();
        accountRoleInfo.setRoleId(studentRoleId);
        accountRoleInfo.setExpireTime(businessDefaultExpireConfig.getAccountRole());

        ApplyUserAccountDto applyUserAccountDto = new ApplyUserAccountDto();
        applyUserAccountDto.setPersonInfo(personInfo);
        applyUserAccountDto.setUserInfo(userInfo);
        applyUserAccountDto.setAccountInfo(accountInfo);
        applyUserAccountDto.setUserAuthInfoList(userAuthInfoList);
        applyUserAccountDto.setAccountRoleInfoList(List.of(accountRoleInfo));
        return applyUserAccountDto;
    }

    /**
     * 构建用户认证信息
     *
     * @param authKey         认证标识
     * @param authKeyType     认证标识类型
     * @param encodedPassword 加密后的密码
     * @return 用户认证信息
     */
    private UserAuthInfoDto buildUserAuthInfo(String authKey, String authKeyType, String encodedPassword) {
        UserAuthInfoDto userAuthInfo = new UserAuthInfoDto();
        userAuthInfo.setAuthType(UserAuthType.PASSWORD.getCode());
        userAuthInfo.setAuthKey(authKey);
        userAuthInfo.setAuthKeyType(authKeyType);
        userAuthInfo.setAuthSecret(encodedPassword);
        userAuthInfo.setExpireTime(businessDefaultExpireConfig.getUserAuth());
        return userAuthInfo;
    }
}
