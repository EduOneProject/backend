package io.github.eduoneproject.eduone.business.gateway.resolver;

import io.github.eduoneproject.eduone.business.gateway.request.CreateRoleRequest;
import io.github.eduoneproject.eduone.business.gateway.request.UpdateRoleRequest;
import io.github.eduoneproject.eduone.business.gateway.response.CommonBusinessResponse;
import io.github.eduoneproject.eduone.business.kernel.appservice.RoleAppService;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.CreateRoleDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.UpdateRoleDto;
import io.github.eduoneproject.eduone.common.consts.CommonExceptionCode;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

/**
 * 角色管理接口
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Controller
public class RoleMutationResolver {
    private final RoleAppService roleAppService;

    /**
     * 创建角色
     *
     * @param request 创建角色请求参数
     * @return 角色ID
     */
    @MutationMapping
    public CommonBusinessResponse<String> createRole(@Argument @Valid CreateRoleRequest request) {
        CreateRoleDto dto = new CreateRoleDto();
        dto.setRoleCode(request.getRoleCode());
        dto.setRoleName(request.getRoleName());
        dto.setRoleType(request.getRoleType());
        dto.setDataScope(request.getDataScope());
        dto.setSort(request.getSort());
        dto.setStatus(request.getStatus());
        dto.setDescription(request.getDescription());
        return CommonBusinessResponse.success(roleAppService.createRole(dto));
    }

    /**
     * 更新角色
     *
     * @param request 更新角色请求参数
     * @return 是否更新成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> updateRole(@Argument @Valid UpdateRoleRequest request) {
        UpdateRoleDto dto = new UpdateRoleDto();
        dto.setId(request.getId());
        dto.setRoleCode(request.getRoleCode());
        dto.setRoleName(request.getRoleName());
        dto.setRoleType(request.getRoleType());
        dto.setDataScope(request.getDataScope());
        dto.setSort(request.getSort());
        dto.setDescription(request.getDescription());
        roleAppService.updateRole(dto);
        return CommonBusinessResponse.success(true);
    }

    /**
     * 删除角色
     *
     * @param id 角色ID
     * @return 是否删除成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> deleteRole(@Argument String id) {
        if (StringUtils.isBlank(id)) {
            return CommonBusinessResponse.failure(CommonExceptionCode.PARAM_REQUIRED, "角色ID不能为空");
        }
        roleAppService.deleteRole(id);
        return CommonBusinessResponse.success(true);
    }

    /**
     * 启用角色
     *
     * @param id 角色ID
     * @return 是否启用成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> enableRole(@Argument String id) {
        if (StringUtils.isBlank(id)) {
            return CommonBusinessResponse.failure(CommonExceptionCode.PARAM_REQUIRED, "角色ID不能为空");
        }
        roleAppService.enableRole(id);
        return CommonBusinessResponse.success(true);
    }

    /**
     * 停用角色
     *
     * @param id 角色ID
     * @return 是否停用成功
     */
    @MutationMapping
    public CommonBusinessResponse<Boolean> disableRole(@Argument String id) {
        if (StringUtils.isBlank(id)) {
            return CommonBusinessResponse.failure(CommonExceptionCode.PARAM_REQUIRED, "角色ID不能为空");
        }
        roleAppService.disableRole(id);
        return CommonBusinessResponse.success(true);
    }
}
