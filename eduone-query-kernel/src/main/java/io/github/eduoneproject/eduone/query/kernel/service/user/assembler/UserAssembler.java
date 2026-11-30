package io.github.eduoneproject.eduone.query.kernel.service.user.assembler;

import io.github.eduoneproject.eduone.query.kernel.repository.user.dto.UserDto;
import io.github.eduoneproject.eduone.query.kernel.service.user.model.UserModel;

/**
 * 用户模型组装器
 *
 * @author summerain0
 */
public class UserAssembler {
    public static UserModel assemble(UserDto dto) {
        if (dto == null) {
            return null;
        }
        UserModel model = new UserModel();
        model.setId(dto.getId());
        model.setUserNo(dto.getUserNo());
        model.setPersonId(dto.getPersonId());
        model.setUserType(dto.getUserType());
        model.setUserName(dto.getUserName());
        model.setAvatar(dto.getAvatar());
        model.setStatus(dto.getStatus());
        model.setLastLoginTime(dto.getLastLoginTime());
        model.setLastLoginIp(dto.getLastLoginIp());
        model.setCreateUserId(dto.getCreateUserId());
        model.setCreateTime(dto.getCreateTime());
        model.setUpdateUserId(dto.getUpdateUserId());
        model.setUpdateTime(dto.getUpdateTime());
        return model;
    }
}
