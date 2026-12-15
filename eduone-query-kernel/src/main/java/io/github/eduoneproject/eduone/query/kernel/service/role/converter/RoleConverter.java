package io.github.eduoneproject.eduone.query.kernel.service.role.converter;

import io.github.eduoneproject.eduone.query.kernel.repository.role.param.RoleRParam;
import io.github.eduoneproject.eduone.query.kernel.service.role.param.RoleKParam;

/**
 * 角色模型转换器
 *
 * @author summerain0
 */
public class RoleConverter {
    public static RoleRParam convert(RoleKParam kParam) {
        if (kParam == null) {
            return new RoleRParam();
        }
        RoleRParam rParam = new RoleRParam();
        rParam.setIdList(kParam.getIdList());
        rParam.setRoleCode(kParam.getRoleCode());
        rParam.setRoleName(kParam.getRoleName());
        rParam.setRoleType(kParam.getRoleType());
        rParam.setDataScope(kParam.getDataScope());
        rParam.setStatus(kParam.getStatus());
        return rParam;
    }
}
