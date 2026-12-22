package io.github.eduoneproject.eduone.business.kernel.appservice.impl;

import io.github.eduoneproject.eduone.business.common.consts.BusinessExceptionCode;
import io.github.eduoneproject.eduone.business.kernel.appservice.UserAccountAppService;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ApplyUserAccountDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ApplyUserAccountResultDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ChangePasswordDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.*;
import io.github.eduoneproject.eduone.business.kernel.domain.account.command.*;
import io.github.eduoneproject.eduone.business.kernel.domain.person.command.CreatePersonCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.person.command.DeletePersonCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.user.command.*;
import io.github.eduoneproject.eduone.business.kernel.service.UserAuthLockService;
import io.github.eduoneproject.eduone.common.consts.CommonExceptionCode;
import io.github.eduoneproject.eduone.common.exception.BasicRuntimeException;
import io.github.eduoneproject.eduone.common.util.IdUtils;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus;
import io.github.eduoneproject.eduone.query.contract.UserAccountQueryApi;
import io.github.eduoneproject.eduone.query.contract.view.AccountView;
import io.github.eduoneproject.eduone.query.contract.view.UserAuthView;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.axonframework.commandhandling.gateway.CommandGateway;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.*;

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
    private final UserAuthLockService userAuthLockService;

    /**
     * 申请用户账号
     *
     * @param dto 申请用户账号命令
     * @return 申请用户账号结果
     */
    @Override
    public ApplyUserAccountResultDto applyUserAccount(ApplyUserAccountDto dto) {
        validate(dto);

        PersonInfoDto personInfo = dto.getPersonInfo();
        UserInfoDto userInfo = dto.getUserInfo();
        AccountInfoDto accountInfo = dto.getAccountInfo();
        List<UserAuthInfoDto> userAuthInfoList = dto.getUserAuthInfoList() == null ? List.of() : dto.getUserAuthInfoList();
        List<AccountRoleInfoDto> accountRoleInfoList = dto.getAccountRoleInfoList() == null ? List.of() : dto.getAccountRoleInfoList();

        String personId = IdUtils.simpleUuid();
        String userId = IdUtils.simpleUuid();
        String accountId = IdUtils.simpleUuid();
        OffsetDateTime createTime = OffsetDateTime.now();

        boolean personCreated = false;
        boolean userCreated = false;
        boolean accountCreated = false;
        List<String> createdAuthIds = new ArrayList<>();
        List<String> grantedRoleIdList = new ArrayList<>();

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

            for (AccountRoleInfoDto accountRoleInfo : accountRoleInfoList) {
                GrantAccountRoleCommand command = buildGrantAccountRoleCommand(accountId, accountRoleInfo, createTime);
                commandGateway.sendAndWait(command);
                grantedRoleIdList.add(accountRoleInfo.getRoleId());
            }

            log.info("用户账号创建成功，personId={}, userId={}, accountId={}, roleCount={}",
                    personId, userId, accountId, grantedRoleIdList.size());
        } catch (Exception e) {
            log.error("用户账号创建失败，开始反向补偿，personId={}, userId={}, accountId={}", personId, userId, accountId, e);
            compensate(accountId, accountCreated, grantedRoleIdList, createdAuthIds, userId, userCreated, personId, personCreated);
            throw new BasicRuntimeException("用户账号创建失败", e);
        }

        ApplyUserAccountResultDto result = new ApplyUserAccountResultDto();
        result.setPersonId(personId);
        result.setUserId(userId);
        result.setAccountId(accountId);
        return result;
    }

    /**
     * 修改密码
     * <p>更新该用户所有认证方式的密码</p>
     *
     * @param dto 修改密码参数
     */
    @Override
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

        // 修改密码后重置所有认证方式的连续失败次数并解除锁定
        for (UserAuthView userAuthView : userAuthViewList) {
            userAuthLockService.reset(userAuthView.getId());
        }

        log.info("用户密码修改成功，userId={}, authCount={}", userId, userAuthViewList.size());
    }

    /**
     * 启用账户
     *
     * @param accountId 账户ID
     */
    @Override
    public void enableAccount(String accountId) {
        validateAccountId(accountId);

        EnableAccountCommand command = new EnableAccountCommand();
        command.setId(accountId);
        command.setEnableTime(OffsetDateTime.now());
        commandGateway.sendAndWait(command);

        log.info("账户启用成功，accountId={}", accountId);
    }

    /**
     * 停用账户
     * <p>停用后该账户无法登录</p>
     *
     * @param accountId 账户ID
     */
    @Override
    public void disableAccount(String accountId) {
        validateAccountId(accountId);

        DisableAccountCommand command = new DisableAccountCommand();
        command.setId(accountId);
        command.setDisableTime(OffsetDateTime.now());
        commandGateway.sendAndWait(command);

        log.info("账户停用成功，accountId={}", accountId);
    }

    /**
     * 启用用户
     * <p>不同步启用该用户的账户，账户需人工单独启用</p>
     *
     * @param userId 用户ID
     */
    @Override
    public void enableUser(String userId) {
        validateUserId(userId);

        EnableUserCommand command = new EnableUserCommand();
        command.setId(userId);
        command.setEnableTime(OffsetDateTime.now());
        commandGateway.sendAndWait(command);

        log.info("用户启用成功，userId={}", userId);
    }

    /**
     * 停用用户
     * <p>同步停用该用户的所有账户</p>
     *
     * @param userId 用户ID
     */
    @Override
    public void disableUser(String userId) {
        validateUserId(userId);

        DisableUserCommand command = new DisableUserCommand();
        command.setId(userId);
        command.setDisableTime(OffsetDateTime.now());
        commandGateway.sendAndWait(command);

        AccountView accountView = userAccountQueryApi.getAccountInfoByUserId(userId);
        if (accountView == null) {
            log.info("用户停用成功，该用户无账户，userId={}", userId);
            return;
        }

        OffsetDateTime disableTime = OffsetDateTime.now();
        if (!Objects.equals(accountView.getStatus(), AccountStatus.INACTIVE.getCode())) {
            DisableAccountCommand disableAccountCommand = new DisableAccountCommand();
            disableAccountCommand.setId(accountView.getId());
            disableAccountCommand.setDisableTime(disableTime);
            commandGateway.sendAndWait(disableAccountCommand);
        }

        log.info("用户停用成功，已同步停用账户，userId={}, accountId={}", userId, accountView.getId());
    }

    /**
     * 校验账户ID
     *
     * @param accountId 账户ID
     */
    private void validateAccountId(String accountId) {
        if (StringUtils.isBlank(accountId)) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "账户ID不能为空");
        }
    }

    /**
     * 校验用户ID
     *
     * @param userId 用户ID
     */
    private void validateUserId(String userId) {
        if (StringUtils.isBlank(userId)) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "用户ID不能为空");
        }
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
        if (userAuthInfoList != null) {
            Set<String> authKeys = new HashSet<>();
            for (UserAuthInfoDto authInfo : userAuthInfoList) {
                if (authInfo == null || StringUtils.isBlank(authInfo.getAuthKey())) {
                    throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "认证标识不能为空");
                }
                if (StringUtils.isBlank(authInfo.getAuthKeyType())) {
                    throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "认证标识类型不能为空");
                }
                if (!authKeys.add(authInfo.getAuthKey())) {
                    throw new BasicRuntimeException(
                            CommonExceptionCode.PARAM_INVALID.getCode(),
                            "认证标识不能重复：" + authInfo.getAuthKey()
                    );
                }
            }
        }
        List<AccountRoleInfoDto> accountRoleInfoList = command.getAccountRoleInfoList();
        if (accountRoleInfoList == null) {
            return;
        }
        Set<String> roleIds = new HashSet<>();
        for (AccountRoleInfoDto accountRoleInfo : accountRoleInfoList) {
            if (accountRoleInfo == null || StringUtils.isBlank(accountRoleInfo.getRoleId())) {
                throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "角色ID不能为空");
            }
            if (!roleIds.add(accountRoleInfo.getRoleId())) {
                throw new BasicRuntimeException(
                        CommonExceptionCode.PARAM_INVALID.getCode(),
                        "角色不能重复：" + accountRoleInfo.getRoleId()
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
     * 反向补偿：账号角色 -> 账号 -> 用户认证 -> 用户 -> 人员
     * <p>每个补偿命令单独执行，单个补偿失败不影响其余补偿</p>
     *
     * @param accountId      账号ID
     * @param accountCreated 账号是否已创建
     * @param grantedRoleIds 已授予的角色ID列表
     * @param createdAuthIds 已创建的用户认证ID列表
     * @param userId         用户ID
     * @param userCreated    用户是否已创建
     * @param personId       人员ID
     * @param personCreated  人员是否已创建
     */
    private void compensate(
            String accountId, boolean accountCreated,
            List<String> grantedRoleIds,
            List<String> createdAuthIds,
            String userId, boolean userCreated,
            String personId, boolean personCreated
    ) {
        OffsetDateTime compensateTime = OffsetDateTime.now();

        if (accountCreated) {
            for (String roleId : grantedRoleIds) {
                safeCompensate("账号角色：" + roleId, () -> {
                    RevokeAccountRoleCommand command = new RevokeAccountRoleCommand();
                    command.setId(accountId);
                    command.setRoleId(roleId);
                    command.setRevokeTime(compensateTime);
                    commandGateway.sendAndWait(command);
                });
            }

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
        command.setPhoneNumber(personInfo.getPhoneNumber());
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
        command.setAuthKeyType(authInfo.getAuthKeyType());
        command.setAuthSecret(authInfo.getAuthSecret());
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

    /**
     * 构建授权账号角色命令
     *
     * @param accountId       账号ID
     * @param accountRoleInfo 账号角色信息
     * @param grantTime       授权时间
     * @return 授权账号角色命令
     */
    private GrantAccountRoleCommand buildGrantAccountRoleCommand(
            String accountId,
            AccountRoleInfoDto accountRoleInfo,
            OffsetDateTime grantTime
    ) {
        GrantAccountRoleCommand command = new GrantAccountRoleCommand();
        command.setId(accountId);
        command.setRoleId(accountRoleInfo.getRoleId());
        command.setGrantTime(grantTime);
        command.setExpireTime(accountRoleInfo.getExpireTime());
        return command;
    }
}
