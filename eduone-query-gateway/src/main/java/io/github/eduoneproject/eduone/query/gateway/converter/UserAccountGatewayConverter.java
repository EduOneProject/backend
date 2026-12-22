package io.github.eduoneproject.eduone.query.gateway.converter;

import io.github.eduoneproject.eduone.query.common.domain.enums.OrderDirection;
import io.github.eduoneproject.eduone.query.gateway.request.useraccount.UserAccountRequest;
import io.github.eduoneproject.eduone.query.gateway.request.useraccount.UserAccountSortRequest;
import io.github.eduoneproject.eduone.query.gateway.request.useraccount.nested.*;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAccountSortParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.UserAccountKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.*;

/**
 * 用户账号模型转换器
 *
 * @author summerain0
 */
public class UserAccountGatewayConverter {
    public static UserAccountKParam convert(UserAccountRequest request) {
        if (request == null) {
            return new UserAccountKParam();
        }
        UserAccountKParam param = new UserAccountKParam();
        param.setAccount(convert(request.getAccount()));
        param.setUser(convert(request.getUser()));
        param.setPerson(convert(request.getPerson()));
        param.setUserAuth(convert(request.getUserAuth()));
        param.setAccountRole(convert(request.getAccountRole()));
        return param;
    }

    public static UserAccountSortParam convert(UserAccountSortRequest request) {
        if (request == null) {
            return null;
        }
        UserAccountSortParam param = new UserAccountSortParam();
        param.setField(request.getField());
        param.setDirection(request.getDirection() == null ? OrderDirection.ASC : request.getDirection());
        return param;
    }

    private static AccountKParam convert(AccountRequest request) {
        if (request == null) {
            return null;
        }
        AccountKParam param = new AccountKParam();
        param.setAccountIdList(request.getAccountIdList());
        param.setChannelList(request.getChannelList());
        param.setStatus(request.getStatus());
        return param;
    }

    private static UserKParam convert(UserRequest request) {
        if (request == null) {
            return null;
        }
        UserKParam param = new UserKParam();
        param.setUserIdList(request.getUserIdList());
        param.setUserNoList(request.getUserNoList());
        param.setUserName(request.getUserName());
        param.setStatus(request.getStatus());
        return param;
    }

    private static PersonKParam convert(PersonRequest request) {
        if (request == null) {
            return null;
        }
        PersonKParam param = new PersonKParam();
        param.setPersonIdList(request.getPersonIdList());
        param.setPersonNoList(request.getPersonNoList());
        param.setRealName(request.getRealName());
        param.setNickName(request.getNickName());
        param.setGender(request.getGender());
        param.setPhoneNumber(request.getPhoneNumber());
        param.setEmail(request.getEmail());
        return param;
    }

    private static UserAuthKParam convert(UserAuthRequest request) {
        if (request == null) {
            return null;
        }
        UserAuthKParam param = new UserAuthKParam();
        param.setAuthType(request.getAuthType());
        param.setAuthKey(request.getAuthKey());
        param.setAuthKeyType(request.getAuthKeyType());
        param.setStatus(request.getStatus());
        return param;
    }

    private static AccountRoleKParam convert(AccountRoleRequest request) {
        if (request == null) {
            return null;
        }
        AccountRoleKParam param = new AccountRoleKParam();
        param.setRoleIdList(request.getRoleIdList());
        param.setRoleCategoryList(request.getRoleCategoryList());
        param.setStatus(request.getStatus());
        return param;
    }
}
