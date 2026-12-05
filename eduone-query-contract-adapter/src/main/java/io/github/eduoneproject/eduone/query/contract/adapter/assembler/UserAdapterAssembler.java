package io.github.eduoneproject.eduone.query.contract.adapter.assembler;

import io.github.eduoneproject.eduone.query.contract.view.UserView;
import io.github.eduoneproject.eduone.query.kernel.service.user.model.UserModel;

/**
 * 用户信息模型组装器
 *
 * @author summerain0
 */
public class UserAdapterAssembler {
    public static UserView assemble(UserModel model) {
        if (model == null) {
            return null;
        }
        UserView view = new UserView();
        view.setId(model.getId());
        view.setUserNo(model.getUserNo());
        view.setPersonId(model.getPersonId());
        view.setUserType(model.getUserType());
        view.setUserName(model.getUserName());
        view.setAvatar(model.getAvatar());
        view.setStatus(model.getStatus());
        view.setLastLoginTime(model.getLastLoginTime());
        view.setLastLoginIp(model.getLastLoginIp());
        view.setCreateUserId(model.getCreateUserId());
        view.setCreateTime(model.getCreateTime());
        view.setUpdateUserId(model.getUpdateUserId());
        view.setUpdateTime(model.getUpdateTime());
        return view;
    }
}
