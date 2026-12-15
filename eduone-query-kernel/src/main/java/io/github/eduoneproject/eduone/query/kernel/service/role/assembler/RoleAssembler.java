package io.github.eduoneproject.eduone.query.kernel.service.role.assembler;

import io.github.eduoneproject.eduone.query.kernel.repository.role.dto.RoleDto;
import io.github.eduoneproject.eduone.query.kernel.service.role.model.RoleModel;

/**
 * 角色模型组装器
 *
 * @author summerain0
 */
public class RoleAssembler {
    public static RoleModel assemble(RoleDto dto) {
        if (dto == null) {
            return null;
        }
        RoleModel model = new RoleModel();
        model.setId(dto.getId());
        model.setRoleCode(dto.getRoleCode());
        model.setRoleName(dto.getRoleName());
        model.setRoleType(dto.getRoleType());
        model.setDataScope(dto.getDataScope());
        model.setSort(dto.getSort());
        model.setStatus(dto.getStatus());
        model.setDescription(dto.getDescription());
        model.setCreateUserId(dto.getCreateUserId());
        model.setCreateTime(dto.getCreateTime());
        model.setUpdateUserId(dto.getUpdateUserId());
        model.setUpdateTime(dto.getUpdateTime());
        return model;
    }
}
