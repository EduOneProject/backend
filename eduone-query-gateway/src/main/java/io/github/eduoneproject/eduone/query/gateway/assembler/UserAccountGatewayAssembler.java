package io.github.eduoneproject.eduone.query.gateway.assembler;

import io.github.eduoneproject.eduone.query.common.converter.CommonConverter;
import io.github.eduoneproject.eduone.query.gateway.response.useraccount.UserAccountResponse;
import io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested.AccountResponse;
import io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested.AccountRoleResponse;
import io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested.PersonResponse;
import io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested.UserAuthResponse;
import io.github.eduoneproject.eduone.query.gateway.response.useraccount.nested.UserResponse;
import io.github.eduoneproject.eduone.query.kernel.service.user.model.UserModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.AccountModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.AccountRoleModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.PersonModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAccountModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAuthModel;

/**
 * 用户账号信息模型组装器
 *
 * @author summerain0
 */
public class UserAccountGatewayAssembler {
    /**
     * 组装用户账号响应
     *
     * @param model 用户账号模型
     * @return 用户账号响应
     */
    public static UserAccountResponse assemble(UserAccountModel model) {
        if (model == null) {
            return null;
        }
        UserAccountResponse response = new UserAccountResponse();
        response.setAccount(assemble(model.getAccount()));
        response.setUser(assemble(model.getUser()));
        response.setPerson(assemble(model.getPerson()));
        response.setUserAuthList(CommonConverter.convert(model.getUserAuthList(), UserAccountGatewayAssembler::assemble));
        response.setAccountRoleList(CommonConverter.convert(model.getAccountRoleList(), UserAccountGatewayAssembler::assemble));
        return response;
    }

    private static AccountResponse assemble(AccountModel model) {
        if (model == null) {
            return null;
        }
        AccountResponse response = new AccountResponse();
        response.setId(model.getId());
        response.setChannel(model.getChannel());
        response.setStatus(model.getStatus());
        response.setExpireTime(model.getExpireTime());
        response.setLockTime(model.getLockTime());
        response.setLockReason(model.getLockReason());
        response.setCreateTime(model.getCreateTime());
        response.setUpdateTime(model.getUpdateTime());
        return response;
    }

    private static UserResponse assemble(UserModel model) {
        if (model == null) {
            return null;
        }
        UserResponse response = new UserResponse();
        response.setId(model.getId());
        response.setUserNo(model.getUserNo());
        response.setUserName(model.getUserName());
        response.setAvatar(model.getAvatar());
        response.setStatus(model.getStatus());
        response.setLastLoginTime(model.getLastLoginTime());
        response.setLastLoginIp(model.getLastLoginIp());
        response.setCreateTime(model.getCreateTime());
        response.setUpdateTime(model.getUpdateTime());
        return response;
    }

    private static PersonResponse assemble(PersonModel model) {
        if (model == null) {
            return null;
        }
        PersonResponse response = new PersonResponse();
        response.setId(model.getId());
        response.setPersonNo(model.getPersonNo());
        response.setRealName(model.getRealName());
        response.setNickName(model.getNickName());
        response.setIdCardType(model.getIdCardType());
        response.setIdCard(model.getIdCard());
        response.setGender(model.getGender());
        response.setPhoneNumber(model.getPhoneNumber());
        response.setEmail(model.getEmail());
        response.setRemark(model.getRemark());
        response.setCreateTime(model.getCreateTime());
        response.setUpdateTime(model.getUpdateTime());
        return response;
    }

    private static UserAuthResponse assemble(UserAuthModel model) {
        if (model == null) {
            return null;
        }
        UserAuthResponse response = new UserAuthResponse();
        response.setAuthType(model.getAuthType());
        response.setAuthKey(model.getAuthKey());
        response.setAuthKeyType(model.getAuthKeyType());
        response.setLastAuthTime(model.getLastAuthTime());
        response.setLastAuthIp(model.getLastAuthIp());
        response.setStatus(model.getStatus());
        response.setExpireTime(model.getExpireTime());
        response.setCreateTime(model.getCreateTime());
        response.setUpdateTime(model.getUpdateTime());
        return response;
    }

    private static AccountRoleResponse assemble(AccountRoleModel model) {
        if (model == null) {
            return null;
        }
        AccountRoleResponse response = new AccountRoleResponse();
        response.setRoleId(model.getRoleId());
        response.setGrantBy(model.getGrantBy());
        response.setGrantTime(model.getGrantTime());
        response.setExpireTime(model.getExpireTime());
        response.setStatus(model.getStatus());
        response.setCreateTime(model.getCreateTime());
        response.setUpdateTime(model.getUpdateTime());
        return response;
    }
}
