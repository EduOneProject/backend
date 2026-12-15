package io.github.eduoneproject.eduone.query.kernel.service.useraccount.assembler;

import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.UserAuthDto;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAuthModel;

/**
 * 用户认证信息模型组装器
 *
 * @author summerain0
 */
public class UserAuthAssembler {
    public static UserAuthModel assemble(UserAuthDto dto) {
        if (dto == null) {
            return null;
        }
        UserAuthModel model = new UserAuthModel();
        model.setId(dto.getId());
        model.setUserId(dto.getUserId());
        model.setAuthType(dto.getAuthType());
        model.setAuthKey(dto.getAuthKey());
        model.setAuthSecret(dto.getAuthSecret());
        model.setFailCount(dto.getFailCount());
        model.setMaxFailCount(dto.getMaxFailCount());
        model.setLockUntil(dto.getLockUntil());
        model.setLastAuthTime(dto.getLastAuthTime());
        model.setLastAuthIp(dto.getLastAuthIp());
        model.setStatus(dto.getStatus());
        model.setExpireTime(dto.getExpireTime());
        model.setCreateTime(dto.getCreateTime());
        model.setUpdateTime(dto.getUpdateTime());
        return model;
    }
}
