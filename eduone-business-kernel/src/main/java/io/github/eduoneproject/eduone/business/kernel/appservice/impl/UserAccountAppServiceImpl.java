package io.github.eduoneproject.eduone.business.kernel.appservice.impl;

import io.github.eduoneproject.eduone.business.common.consts.BusinessExceptionCode;
import io.github.eduoneproject.eduone.business.kernel.appservice.UserAccountAppService;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ApplyUserAccountDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ChangePasswordDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.AccountInfoDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.PersonInfoDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.UserAuthInfoDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.UserInfoDto;
import io.github.eduoneproject.eduone.business.kernel.domain.account.command.CreateAccountCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.account.command.DeleteAccountCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.person.command.CreatePersonCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.person.command.DeletePersonCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.CreateUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.CreateUserCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.DeleteUserCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.RemoveUserAuthCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.UpdateUserAuthCommand;
import io.github.eduoneproject.eduone.common.consts.CommonExceptionCode;
import io.github.eduoneproject.eduone.common.exception.BasicRuntimeException;
import io.github.eduoneproject.eduone.common.util.IdUtils;
import io.github.eduoneproject.eduone.query.contract.UserAccountQueryApi;
import io.github.eduoneproject.eduone.query.contract.view.UserAuthView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * 用户账号业务类实现
 *
 * @author summerain0
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UserAccountAppServiceImpl implements UserAccountAppService {
    private final CommandGateway commandGateway;
    private final UserAccountQueryApi userAccountQueryApi;
    private final PasswordEncoder passwordEncoder;

    /**
     * 申请用户账号
     *
     * @param dto 申请用户账号命令
     */
    @Override
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void applyUserAccount(ApplyUserAccountDto dto) {
        validate(dto);

        PersonInfoDto personInfo = dto.getPersonInfo();
        UserInfoDto userInfo = dto.getUserInfo();
        AccountInfoDto accountInfo = dto.getAccountInfo();
        List<UserAuthInfoDto> userAuthInfoList = dto.getUserAuthInfoList() == null ? List.of() : dto.getUserAuthInfoList();

        String personId = IdUtils.uuid();
        String userId = IdUtils.uuid();
        String accountId = IdUtils.uuid();
        OffsetDateTime createTime = OffsetDateTime.now();

        boolean personCreated = false;
        boolean userCreated = false;
        boolean accountCreated = false;
        List<String> createdAuthIds = new ArrayList<>();

        try {
            commandGateway.sendAndWait(buildCreatePersonCommand(personId, personInfo, createTime));
            personCreated = true;

            commandGateway.sendAndWait(buildCreateUserCommand(userId, personId, userInfo, createTime));
            userCreated = true;

            for (UserAuthInfoDto authInfo : userAuthInfoList) {
                CreateUserAuthCommand command = buildCreateUserAuthCommand(userId, authInfo, createTime);
                String authId = command.getAuthId();
                commandGateway.sendAndWait(command);
                createdAuthIds.add(authId);
            }

            commandGateway.sendAndWait(buildCreateAccountCommand(accountId, userId, accountInfo, createTime));
            accountCreated = true;

            log.info("用户账号创建成功，personId={}, userId={}, accountId={}", personId, userId, accountId);
        } catch (Exception e) {
            log.error("用户账号创建失败，开始反向补偿，personId={}, userId={}, accountId={}", personId, userId, accountId, e);
            compensate(accountId, accountCreated, createdAuthIds, userId, userCreated, personId, personCreated);
            throw new BasicRuntimeException("用户账号创建失败", e);
        }
    }

    /**
     * 修改密码
     * <p>更新该用户所有认证方式的密码</p>
     *
     * @param dto 修改密码参数
     */
    @Override
    @Transactional(propagation = Propagation.NOT_SUPPORTED)
    public void changePassword(ChangePasswordDto dto) {
        validateChangePassword(dto);

        String userId = dto.getUserId();
        List<UserAuthView> userAuthViewList = userAccountQueryApi.listUserAuthInfoByUserId(userId);
        if (userAuthViewList == null || userAuthViewList.isEmpty()) {
            throw new BasicRuntimeException(
                    BusinessExceptionCode.USER_AUTH_NOT_FOUND.getCode(),
                    BusinessExceptionCode.USER_AUTH_NOT_FOUND.getDescription()
            );
        }

        // 校验原密码
        boolean oldPasswordMatched = userAuthViewList.stream()
                .filter(userAuthView -> StringUtils.isNotBlank(userAuthView.getAuthSecret()))
                .anyMatch(userAuthView -> passwordEncoder.matches(dto.getOldPassword(), userAuthView.getAuthSecret()));
        if (!oldPasswordMatched) {
            throw new BasicRuntimeException(
                    BusinessExceptionCode.OLD_PASSWORD_INVALID.getCode(),
                    BusinessExceptionCode.OLD_PASSWORD_INVALID.getDescription()
            );
        }

        // 更新所有认证方式的密码
        String encodedPassword = passwordEncoder.encode(dto.getNewPassword());
        OffsetDateTime updateTime = OffsetDateTime.now();
        for (UserAuthView userAuthView : userAuthViewList) {
            UpdateUserAuthCommand command = new UpdateUserAuthCommand();
            command.setAuthId(userAuthView.getId());
            command.setUserId(userAuthView.getUserId());
            command.setAuthSecret(encodedPassword);
            command.setUpdateTime(updateTime);
            commandGateway.sendAndWait(command);
        }

        log.info("用户密码修改成功，userId={}, authCount={}", userId, userAuthViewList.size());
    }

    /**
     * 校验申请参数
     *
     * @param command 申请用户账号命令
     */
    private void validate(ApplyUserAccountDto command) {
        if (command == null) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "申请用户账号命令不能为空");
        }
        if (command.getPersonInfo() == null || command.getUserInfo() == null || command.getAccountInfo() == null) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "人员、用户、账号信息不能为空");
        }
        if (StringUtils.isNotBlank(command.getPersonInfo().getIdCardType())
                && StringUtils.isBlank(command.getPersonInfo().getIdCard())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "证件类型不为空时，证件号不能为空");
        }
        List<UserAuthInfoDto> userAuthInfoList = command.getUserAuthInfoList();
        if (userAuthInfoList == null) {
            return;
        }
        Set<String> authKeys = new HashSet<>();
        for (UserAuthInfoDto authInfo : userAuthInfoList) {
            if (authInfo == null || StringUtils.isBlank(authInfo.getAuthKey())) {
                throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "认证标识不能为空");
            }
            if (!authKeys.add(authInfo.getAuthKey())) {
                throw new BasicRuntimeException(
                        CommonExceptionCode.PARAM_INVALID.getCode(),
                        "认证标识不能重复：" + authInfo.getAuthKey()
                );
            }
        }
    }

    /**
     * 校验修改密码参数
     *
     * @param dto 修改密码参数
     */
    private void validateChangePassword(ChangePasswordDto dto) {
        if (dto == null) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "修改密码参数不能为空");
        }
        if (StringUtils.isBlank(dto.getUserId())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "用户ID不能为空");
        }
        if (StringUtils.isBlank(dto.getOldPassword())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "原密码不能为空");
        }
        if (StringUtils.isBlank(dto.getNewPassword())) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "新密码不能为空");
        }
    }

    /**
     * 反向补偿：账号 -> 用户认证 -> 用户 -> 人员
     * <p>每个补偿命令单独执行，单个补偿失败不影响其余补偿</p>
     *
     * @param accountId      账号ID
     * @param accountCreated 账号是否已创建
     * @param createdAuthIds 已创建的用户认证ID列表
     * @param userId         用户ID
     * @param userCreated    用户是否已创建
     * @param personId       人员ID
     * @param personCreated  人员是否已创建
     */
    private void compensate(
            String accountId, boolean accountCreated,
            List<String> createdAuthIds,
            String userId, boolean userCreated,
            String personId, boolean personCreated
    ) {
        OffsetDateTime compensateTime = OffsetDateTime.now();

        if (accountCreated) {
            safeCompensate("账号", () -> {
                DeleteAccountCommand command = new DeleteAccountCommand();
                command.setId(accountId);
                command.setDeleteTime(compensateTime);
                commandGateway.sendAndWait(command);
            });
        }

        for (String authId : createdAuthIds) {
            safeCompensate("用户认证：" + authId, () -> {
                RemoveUserAuthCommand command = new RemoveUserAuthCommand();
                command.setAuthId(authId);
                command.setUserId(userId);
                command.setRemoveTime(compensateTime);
                commandGateway.sendAndWait(command);
            });
        }

        if (userCreated) {
            safeCompensate("用户", () -> {
                DeleteUserCommand command = new DeleteUserCommand();
                command.setId(userId);
                command.setDeleteTime(compensateTime);
                commandGateway.sendAndWait(command);
            });
        }

        if (personCreated) {
            safeCompensate("人员", () -> {
                DeletePersonCommand command = new DeletePersonCommand();
                command.setId(personId);
                command.setDeleteTime(compensateTime);
                commandGateway.sendAndWait(command);
            });
        }
    }

    /**
     * 执行补偿命令，补偿失败只记录日志，不中断后续补偿
     *
     * @param step   补偿步骤
     * @param action 补偿动作
     */
    private void safeCompensate(String step, Runnable action) {
        try {
            action.run();
        } catch (Exception e) {
            log.error("用户账号创建补偿失败，需要人工介入，step={}", step, e);
        }
    }

    /**
     * 构建创建人员命令
     *
     * @param personId   人员ID
     * @param personInfo 人员信息
     * @param createTime 创建时间
     * @return 创建人员命令
     */
    private CreatePersonCommand buildCreatePersonCommand(
            String personId,
            PersonInfoDto personInfo,
            OffsetDateTime createTime
    ) {
        CreatePersonCommand command = new CreatePersonCommand();
        command.setId(personId);
        command.setPersonNo(personInfo.getPersonNo());
        command.setRealName(personInfo.getRealName());
        command.setNickName(personInfo.getNickName());
        command.setIdCardType(personInfo.getIdCardType());
        command.setIdCard(personInfo.getIdCard());
        command.setGender(personInfo.getGender());
        command.setMobile(personInfo.getMobile());
        command.setEmail(personInfo.getEmail());
        command.setRemark(personInfo.getRemark());
        command.setCreateTime(createTime);
        return command;
    }

    /**
     * 构建创建用户命令
     *
     * @param userId     用户ID
     * @param personId   人员ID
     * @param userInfo   用户信息
     * @param createTime 创建时间
     * @return 创建用户命令
     */
    private CreateUserCommand buildCreateUserCommand(
            String userId,
            String personId,
            UserInfoDto userInfo,
            OffsetDateTime createTime
    ) {
        CreateUserCommand command = new CreateUserCommand();
        command.setId(userId);
        command.setUserNo(userInfo.getUserNo());
        command.setPersonId(personId);
        command.setUserName(userInfo.getUserName());
        command.setAvatar(userInfo.getAvatar());
        command.setStatus(userInfo.getStatus());
        command.setCreateTime(createTime);
        return command;
    }

    /**
     * 构建创建用户认证命令
     *
     * @param userId     用户ID
     * @param authInfo   用户认证信息
     * @param createTime 创建时间
     * @return 创建用户认证命令
     */
    private CreateUserAuthCommand buildCreateUserAuthCommand(
            String userId,
            UserAuthInfoDto authInfo,
            OffsetDateTime createTime
    ) {
        CreateUserAuthCommand command = new CreateUserAuthCommand();
        command.setUserId(userId);
        command.setAuthType(authInfo.getAuthType());
        command.setAuthKey(authInfo.getAuthKey());
        command.setAuthSecret(authInfo.getAuthSecret());
        command.setFailCount(authInfo.getFailCount());
        command.setMaxFailCount(authInfo.getMaxFailCount());
        command.setExpireTime(authInfo.getExpireTime());
        command.setCreateTime(createTime);
        return command;
    }

    /**
     * 构建创建账号命令
     *
     * @param accountId   账号ID
     * @param userId      用户ID
     * @param accountInfo 账号信息
     * @param createTime  创建时间
     * @return 创建账号命令
     */
    private CreateAccountCommand buildCreateAccountCommand(
            String accountId,
            String userId,
            AccountInfoDto accountInfo,
            OffsetDateTime createTime
    ) {
        CreateAccountCommand command = new CreateAccountCommand();
        command.setId(accountId);
        command.setUserId(userId);
        command.setChannel(accountInfo.getChannel());
        command.setStatus(accountInfo.getStatus());
        command.setExpireTime(accountInfo.getExpireTime());
        command.setCreateTime(createTime);
        return command;
    }
}
