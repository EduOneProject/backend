package io.github.eduoneproject.eduone.query.kernel.service.useraccount.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.github.eduoneproject.eduone.common.domain.DataPage;
import io.github.eduoneproject.eduone.query.common.converter.CommonConverter;
import io.github.eduoneproject.eduone.query.kernel.repository.person.PersonQueryRepository;
import io.github.eduoneproject.eduone.query.kernel.repository.person.dto.PersonDto;
import io.github.eduoneproject.eduone.query.kernel.repository.user.UserQueryRepository;
import io.github.eduoneproject.eduone.query.kernel.repository.user.dto.UserDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.UserAccountQueryRepository;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.AccountDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.UserAuthDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAccountRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAccountSortParam;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAuthRParam;
import io.github.eduoneproject.eduone.query.kernel.scope.ScopeInjector;
import io.github.eduoneproject.eduone.query.kernel.service.user.assembler.UserAssembler;
import io.github.eduoneproject.eduone.query.kernel.service.user.model.UserModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.UserAccountQueryService;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.assembler.AccountAssembler;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.assembler.PersonAssembler;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.assembler.UserAuthAssembler;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.converter.UserAccountConverter;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.AccountModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.PersonModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAccountModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAuthModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.UserAccountKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.utils.UserAccountModelEnricher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * 用户账户信息查询接口服务实现类
 *
 * @author summerain0
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UserAccountQueryServiceImpl implements UserAccountQueryService {
    private final UserAccountQueryRepository userAccountQueryRepository;
    private final UserQueryRepository userQueryRepository;
    private final PersonQueryRepository personQueryRepository;
    private final ScopeInjector scopeInjector;
    private final UserAccountModelEnricher userAccountModelEnricher;

    @Override
    public DataPage<UserAccountModel> pageUserAccount(DataPage<?> page, UserAccountKParam param, List<UserAccountSortParam> sortList) {
        IPage<UserDto> convertPage = CommonConverter.convert2IPage(page);
        UserAccountRParam rParam = scopeInjector.inject(UserAccountConverter.convert(param));
        Page<UserDto> dtoPage = userQueryRepository.pageUserAccountList(convertPage, rParam, sortList);
        return userAccountModelEnricher.assemblePage(dtoPage);
    }

    @Override
    public UserAuthModel getUniqueUserAuthInfo(String authKey) {
        if (StringUtils.isBlank(authKey)) {
            return null;
        }
        UserAuthRParam userAuthRParam = new UserAuthRParam();
        userAuthRParam.setAuthKey(authKey);
        List<UserAuthDto> dtoList = userAccountQueryRepository.listUserAuth(userAuthRParam);
        if (CollectionUtils.isEmpty(dtoList)) {
            return null;
        }
        if (dtoList.size() > 1) {
            log.error("用户认证信息重复，authKey：{}", authKey);
            throw new RuntimeException("用户认证信息重复");
        }
        UserAuthDto dto = dtoList.getFirst();
        return UserAuthAssembler.assemble(dto);
    }

    @Override
    public List<UserAuthModel> listUserAuthInfoByUserId(String userId) {
        if (StringUtils.isBlank(userId)) {
            return Collections.emptyList();
        }
        UserAuthRParam userAuthRParam = new UserAuthRParam();
        userAuthRParam.setUserIdList(Collections.singletonList(userId));
        List<UserAuthDto> dtoList = userAccountQueryRepository.listUserAuth(userAuthRParam);
        if (CollectionUtils.isEmpty(dtoList)) {
            return Collections.emptyList();
        }
        return CommonConverter.convert(dtoList, UserAuthAssembler::assemble);
    }

    @Override
    public AccountModel getAccountInfo(String accountId) {
        if (StringUtils.isBlank(accountId)) {
            return null;
        }
        AccountDto accountDto = userAccountQueryRepository.getAccountInfoById(accountId);
        return AccountAssembler.assemble(accountDto);
    }

    @Override
    public AccountModel getAccountInfoByUserId(String userId) {
        if (StringUtils.isBlank(userId)) {
            return null;
        }
        AccountDto accountDto = userAccountQueryRepository.getAccountInfoByUserId(userId);
        return AccountAssembler.assemble(accountDto);
    }

    @Override
    public UserModel getUserInfo(String userId) {
        if (StringUtils.isBlank(userId)) {
            return null;
        }
        UserDto userDto = userQueryRepository.getUserInfoById(userId);
        return UserAssembler.assemble(userDto);
    }

    @Override
    public PersonModel getUniquePersonInfoByIdCard(String idCardType, String idCard) {
        if (StringUtils.isBlank(idCardType) || StringUtils.isBlank(idCard)) {
            return null;
        }
        List<PersonDto> dtoList = personQueryRepository.listPersonByIdCard(idCardType, idCard);
        return assembleUniquePerson(dtoList, "证件类型+证件号");
    }

    @Override
    public PersonModel getUniquePersonInfoByPhoneNumber(String phoneNumber) {
        if (StringUtils.isBlank(phoneNumber)) {
            return null;
        }
        List<PersonDto> dtoList = personQueryRepository.listPersonByPhoneNumber(phoneNumber);
        return assembleUniquePerson(dtoList, "手机号");
    }

    /**
     * 组装唯一人员信息
     *
     * @param dtoList 人员信息列表
     * @param label   唯一标识描述
     * @return 人员信息
     */
    private PersonModel assembleUniquePerson(List<PersonDto> dtoList, String label) {
        if (CollectionUtils.isEmpty(dtoList)) {
            return null;
        }
        if (dtoList.size() > 1) {
            log.error("人员信息重复，{}", label);
            throw new RuntimeException("人员信息重复");
        }
        return PersonAssembler.assemble(dtoList.getFirst());
    }
}
