package io.github.eduoneproject.eduone.query.contract.adapter.assembler;

import io.github.eduoneproject.eduone.query.contract.view.UserAuthView;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAuthModel;

/**
 * 用户认证信息模型组装器
 *
 * @author summerain0
 */
public class UserAuthAdapterAssembler {
    public static UserAuthView assemble(UserAuthModel model) {
        if (model == null) {
            return null;
        }
        UserAuthView view = new UserAuthView();
        view.setId(model.getId());
        view.setUserId(model.getUserId());
        view.setAuthType(model.getAuthType());
        view.setAuthKey(model.getAuthKey());
        view.setAuthSecret(model.getAuthSecret());
        view.setFailCount(model.getFailCount());
        view.setMaxFailCount(model.getMaxFailCount());
        view.setLockUntil(model.getLockUntil());
        view.setLastAuthTime(model.getLastAuthTime());
        view.setLastAuthIp(model.getLastAuthIp());
        view.setStatus(model.getStatus());
        view.setExpireTime(model.getExpireTime());
        view.setCreateTime(model.getCreateTime());
        view.setUpdateTime(model.getUpdateTime());
        return view;
    }
}
