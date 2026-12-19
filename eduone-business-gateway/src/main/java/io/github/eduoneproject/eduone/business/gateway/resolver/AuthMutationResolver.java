package io.github.eduoneproject.eduone.business.gateway.resolver;

import io.github.eduoneproject.eduone.business.gateway.response.CommonBusinessResponse;
import io.github.eduoneproject.eduone.business.gateway.response.RotateAccessTokenResponse;
import io.github.eduoneproject.eduone.business.kernel.appservice.AuthAppService;
import io.github.eduoneproject.eduone.business.kernel.service.model.RotateAccessTokenResult;
import io.github.eduoneproject.eduone.common.annotation.OptionalLogin;
import io.github.eduoneproject.eduone.common.consts.CommonExceptionCode;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContextLocal;
import io.github.eduoneproject.eduone.common.domain.context.UserIdentity;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

import java.util.Optional;

/**
 * 用户登录接口
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Controller
public class AuthMutationResolver {
    private final AuthAppService authAppService;

    /**
     * 轮换访问令牌
     *
     * @param refreshToken 刷新令牌
     * @return 访问令牌和刷新令牌
     */
    @OptionalLogin
    @MutationMapping
    public CommonBusinessResponse<RotateAccessTokenResponse> rotateAccessToken(@Argument String refreshToken) {
        if (StringUtils.isBlank(refreshToken)) {
            return CommonBusinessResponse.failure(CommonExceptionCode.PARAM_REQUIRED, "刷新令牌不能为空");
        }
        RotateAccessTokenResult rotateAccessTokenResult = authAppService.rotateAccessToken(refreshToken);
        RotateAccessTokenResult.ResultCode resultCode = rotateAccessTokenResult.getResultCode();

        if (resultCode == RotateAccessTokenResult.ResultCode.SUCCESS) { // 正常轮换
            RotateAccessTokenResponse response = new RotateAccessTokenResponse();
            response.setAccessToken(rotateAccessTokenResult.getAccessToken());
            response.setRefreshToken(rotateAccessTokenResult.getRefreshToken());
            return CommonBusinessResponse.success(response);
        } else if (resultCode == RotateAccessTokenResult.ResultCode.CONFLICT_IN_GRACE_WINDOW) { // 宽限期轮换
            return CommonBusinessResponse.failure(CommonExceptionCode.CONTINUE, "宽限期轮换，请继续使用当前令牌");
        } else { // 其他情况
            return CommonBusinessResponse.failure(CommonExceptionCode.UNAUTHORIZED, null);
        }
    }

    /**
     * 登出
     *
     * @return 是否登出成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> logout() {
        String sessionId = Optional.ofNullable(ServiceContextLocal.getServiceContext())
                .map(ServiceContext::getUserIdentity)
                .map(UserIdentity::getSessionId)
                .orElse(null);
        if (StringUtils.isBlank(sessionId)) {
            return CommonBusinessResponse.success(false);
        }
        authAppService.logout(sessionId);
        return CommonBusinessResponse.success(true);
    }

    /**
     * 撤销用户访问令牌
     *
     * @param userId 用户ID
     * @return 是否撤销成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> revokeUserAccessToken(@Argument String userId) {
        if (StringUtils.isBlank(userId)) {
            return CommonBusinessResponse.failure(CommonExceptionCode.PARAM_REQUIRED, "用户ID不能为空");
        }
        authAppService.revokeUserAccessToken(userId);
        return CommonBusinessResponse.success(true);
    }
}
