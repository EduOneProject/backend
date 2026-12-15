package io.github.eduoneproject.eduone.business.kernel.security.auth;

import io.github.eduoneproject.eduone.business.common.consts.BusinessExceptionCode;
import io.github.eduoneproject.eduone.business.kernel.security.model.UserPrincipal;
import io.github.eduoneproject.eduone.business.kernel.service.UserAuthLockService;
import io.github.eduoneproject.eduone.common.consts.CommonExceptionCode;
import io.github.eduoneproject.eduone.common.exception.BasicRuntimeException;
import io.github.eduoneproject.eduone.domain.api.account.consts.AccountStatus;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserAuthStatus;
import io.github.eduoneproject.eduone.domain.api.user.consts.UserStatus;
import io.github.eduoneproject.eduone.query.contract.UserAccountQueryApi;
import io.github.eduoneproject.eduone.query.contract.view.AccountView;
import io.github.eduoneproject.eduone.query.contract.view.UserAuthView;
import io.github.eduoneproject.eduone.query.contract.view.UserView;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Objects;

/**
 * 用户认证器
 *
 * @author summerain0
 */
@Component
@RequiredArgsConstructor
public class UserAuthenticator {
    private final PasswordEncoder passwordEncoder;
    private final UserAccountQueryApi userAccountQueryApi;
    private final UserAuthLockService userAuthLockService;

    /**
     * 认证
     *
     * @param account     账号
     * @param rawPassword 密码
     * @return 认证信息
     * @throws AuthenticationException 认证异常
     */
    public Authentication authenticate(
            String account,
            String rawPassword
    ) throws AuthenticationException {
        if (StringUtils.isBlank(account) || StringUtils.isBlank(rawPassword)) {
            throw new BasicRuntimeException(CommonExceptionCode.PARAM_REQUIRED.getCode(), "账号或密码为空");
        }

        // 验证账号密码
        UserAuthView userAuthView = userAccountQueryApi.getUniqueUserAuthInfo(account);
        if (userAuthView == null) {
            throw new BasicRuntimeException(BusinessExceptionCode.ACCOUNT_NOT_FOUND.getCode(), BusinessExceptionCode.ACCOUNT_NOT_FOUND.getDescription());
        }

        // 检查用户认证状态
        if (Objects.equals(userAuthView.getStatus(), UserAuthStatus.INACTIVE.getCode())) {
            throw new BasicRuntimeException(BusinessExceptionCode.USER_AUTH_INACTIVE.getCode(), BusinessExceptionCode.USER_AUTH_INACTIVE.getDescription());
        }
        // 检查认证方式是否已锁定
        if (userAuthLockService.isLocked(userAuthView.getId())) {
            throw new BasicRuntimeException(BusinessExceptionCode.USER_AUTH_LOCKED.getCode(), BusinessExceptionCode.USER_AUTH_LOCKED.getDescription());
        }

        // 验证密码，认证失败时累计连续失败次数，达到上限则锁定当前认证方式
        boolean passwordMatch = passwordEncoder.matches(rawPassword, userAuthView.getAuthSecret());
        if (!passwordMatch) {
            userAuthLockService.recordFailure(userAuthView.getId());
            throw new BasicRuntimeException(BusinessExceptionCode.ACCOUNT_PASSWORD_INVALID.getCode(), BusinessExceptionCode.ACCOUNT_PASSWORD_INVALID.getDescription());
        }

        UserView userInfoView = userAccountQueryApi.getUserInfoById(userAuthView.getUserId());
        if (userInfoView == null) {
            throw new BasicRuntimeException(BusinessExceptionCode.USER_NOT_FOUND.getCode(), BusinessExceptionCode.USER_NOT_FOUND.getDescription());
        }
        // 检查用户状态
        if (Objects.equals(userInfoView.getStatus(), UserStatus.INACTIVE.getCode())) {
            throw new BasicRuntimeException(BusinessExceptionCode.USER_INACTIVE.getCode(), BusinessExceptionCode.USER_INACTIVE.getDescription());
        }
        if (Objects.equals(userInfoView.getStatus(), UserStatus.LOCKED.getCode())) {
            throw new BasicRuntimeException(BusinessExceptionCode.USER_LOCKED.getCode(), BusinessExceptionCode.USER_LOCKED.getDescription());
        }

        AccountView accountInfoView = userAccountQueryApi.getAccountInfoByUserId(userInfoView.getId());
        if (accountInfoView == null) {
            throw new BasicRuntimeException(BusinessExceptionCode.ACCOUNT_NOT_FOUND.getCode(), BusinessExceptionCode.ACCOUNT_NOT_FOUND.getDescription());
        }
        // 检查账户状态
        if (Objects.equals(accountInfoView.getStatus(), AccountStatus.INACTIVE.getCode())) {
            throw new BasicRuntimeException(BusinessExceptionCode.ACCOUNT_INACTIVE.getCode(), BusinessExceptionCode.ACCOUNT_INACTIVE.getDescription());
        }
        if (Objects.equals(accountInfoView.getStatus(), AccountStatus.LOCKED.getCode())) {
            throw new BasicRuntimeException(BusinessExceptionCode.ACCOUNT_LOCKED.getCode(), BusinessExceptionCode.ACCOUNT_LOCKED.getDescription());
        }

        // 认证成功，重置连续失败次数
        userAuthLockService.reset(userAuthView.getId());

        UserPrincipal principal = UserPrincipal.of(userInfoView.getId(), accountInfoView.getId());
        return new PrincipalAuthenticationToken(principal, Collections.emptyList());
    }
}
