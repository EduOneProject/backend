package io.github.eduoneproject.eduone.query.gateway.assembler;

import io.github.eduoneproject.eduone.query.gateway.response.role.RoleResponse;
import io.github.eduoneproject.eduone.query.kernel.service.role.model.RoleModel;

/**
 * 角色模型组装器
 *
 * @author summerain0
 */
public class RoleGatewayAssembler {
    public static RoleResponse assemble(RoleModel model) {
        if (model == null) {
            return null;
        }
        RoleResponse response = new RoleResponse();
        response.setId(model.getId());
        response.setRoleCode(model.getRoleCode());
        response.setRoleName(model.getRoleName());
        response.setRoleType(model.getRoleType());
        response.setDataScope(model.getDataScope());
        response.setSort(model.getSort());
        response.setStatus(model.getStatus());
        response.setDescription(model.getDescription());
        response.setUpdateUserId(model.getUpdateUserId());
        response.setUpdateTime(model.getUpdateTime());
        response.setCreateUserId(model.getCreateUserId());
        response.setCreateTime(model.getCreateTime());
        return response;
    }
}
