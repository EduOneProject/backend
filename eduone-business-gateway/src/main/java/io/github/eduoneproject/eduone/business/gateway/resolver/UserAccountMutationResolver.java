package io.github.eduoneproject.eduone.business.gateway.resolver;

import io.github.eduoneproject.eduone.business.gateway.request.ChangePasswordRequest;
import io.github.eduoneproject.eduone.business.gateway.response.CommonBusinessResponse;
import io.github.eduoneproject.eduone.business.kernel.appservice.UserAccountAppService;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ChangePasswordDto;
import io.github.eduoneproject.eduone.common.consts.CommonExceptionCode;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContextLocal;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

import java.util.Optional;

/**
 * 用户账户管理接口
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Controller
public class UserAccountMutationResolver {
    private final UserAccountAppService userAccountAppService;

    /**
     * 修改当前账户密码
     *
     * @param request 修改密码请求参数
     * @return 是否修改成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> changePassword(@Argument @Valid ChangePasswordRequest request) {
        String userId = Optional.ofNullable(ServiceContextLocal.getServiceContext())
                .map(ServiceContext::getUserId)
                .orElse(null);
        if (StringUtils.isBlank(userId)) {
            return CommonBusinessResponse.failure(CommonExceptionCode.UNAUTHORIZED, CommonExceptionCode.UNAUTHORIZED.getDescription());
        }

        ChangePasswordDto dto = new ChangePasswordDto();
        dto.setUserId(userId);
        dto.setOldPassword(request.getOldPassword());
        dto.setNewPassword(request.getNewPassword());
        userAccountAppService.changePassword(dto);
        return CommonBusinessResponse.success(true);
    }

    /**
     * 启用账户
     *
     * @param accountId 账户ID
     * @return 是否启用成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> enableAccount(@Argument String accountId) {
        if (StringUtils.isBlank(accountId)) {
            return CommonBusinessResponse.failure(CommonExceptionCode.PARAM_REQUIRED, "账户ID不能为空");
        }
        userAccountAppService.enableAccount(accountId);
        return CommonBusinessResponse.success(true);
    }

    /**
     * 停用账户
     *
     * @param accountId 账户ID
     * @return 是否停用成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> disableAccount(@Argument String accountId) {
        if (StringUtils.isBlank(accountId)) {
            return CommonBusinessResponse.failure(CommonExceptionCode.PARAM_REQUIRED, "账户ID不能为空");
        }
        userAccountAppService.disableAccount(accountId);
        return CommonBusinessResponse.success(true);
    }

    /**
     * 启用用户
     * <p>不同步启用该用户的账户，账户需人工单独启用</p>
     *
     * @param userId 用户ID
     * @return 是否启用成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> enableUser(@Argument String userId) {
        if (StringUtils.isBlank(userId)) {
            return CommonBusinessResponse.failure(CommonExceptionCode.PARAM_REQUIRED, "用户ID不能为空");
        }
        userAccountAppService.enableUser(userId);
        return CommonBusinessResponse.success(true);
    }

    /**
     * 停用用户
     * <p>同步停用该用户的所有账户</p>
     *
     * @param userId 用户ID
     * @return 是否停用成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> disableUser(@Argument String userId) {
        if (StringUtils.isBlank(userId)) {
            return CommonBusinessResponse.failure(CommonExceptionCode.PARAM_REQUIRED, "用户ID不能为空");
        }
        userAccountAppService.disableUser(userId);
        return CommonBusinessResponse.success(true);
    }
}
