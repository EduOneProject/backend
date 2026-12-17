package io.github.eduoneproject.eduone.query.kernel.service.useraccount.assembler;

import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.AccountRoleDto;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.AccountRoleModel;

/**
 * 账号角色信息模型组装器
 *
 * @author summerain0
 */
public class AccountRoleAssembler {
    public static AccountRoleModel assemble(AccountRoleDto dto) {
        if (dto == null) {
            return null;
        }
        AccountRoleModel model = new AccountRoleModel();
        model.setId(dto.getId());
        model.setAccountId(dto.getAccountId());
        model.setRoleId(dto.getRoleId());
        model.setGrantBy(dto.getGrantBy());
        model.setGrantTime(dto.getGrantTime());
        model.setExpireTime(dto.getExpireTime());
        model.setStatus(dto.getStatus());
        model.setCreateTime(dto.getCreateTime());
        model.setUpdateTime(dto.getUpdateTime());
        return model;
    }
}
