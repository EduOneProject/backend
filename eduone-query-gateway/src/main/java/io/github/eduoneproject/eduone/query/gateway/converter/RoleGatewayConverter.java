package io.github.eduoneproject.eduone.query.gateway.converter;

import io.github.eduoneproject.eduone.query.gateway.request.role.RoleRequest;
import io.github.eduoneproject.eduone.query.gateway.request.role.RoleSortRequest;
import io.github.eduoneproject.eduone.query.kernel.repository.role.param.RoleSortParam;
import io.github.eduoneproject.eduone.query.kernel.service.role.param.RoleKParam;

/**
 * 角色模型转换器
 *
 * @author summerain0
 */
public class RoleGatewayConverter {
    public static RoleKParam convert(RoleRequest request) {
        if (request == null) {
            return new RoleKParam();
        }
        RoleKParam param = new RoleKParam();
        param.setIdList(request.getIdList());
        param.setRoleCode(request.getRoleCode());
        param.setRoleName(request.getRoleName());
        param.setRoleType(request.getRoleType());
        param.setDataScope(request.getDataScope());
        param.setStatus(request.getStatus());
        return param;
    }

    public static RoleSortParam convert(RoleSortRequest request) {
        if (request == null) {
            return null;
        }
        RoleSortParam param = new RoleSortParam();
        param.setField(request.getField());
        param.setDirection(request.getDirection());
        return param;
    }
}
