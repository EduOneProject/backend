package io.github.eduoneproject.eduone.query.kernel.service.useraccount.converter;

import io.github.eduoneproject.eduone.query.kernel.repository.person.param.PersonRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.AccountRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.AccountRoleRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAccountRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAuthRParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.UserAccountKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.AccountKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.AccountRoleKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.PersonKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.UserAuthKParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.nested.UserKParam;

/**
 * 用户账号模型转换器
 *
 * @author summerain0
 */
public class UserAccountConverter {
    public static UserAccountRParam convert(UserAccountKParam kParam) {
        if (kParam == null) {
            return new UserAccountRParam();
        }
        UserAccountRParam rParam = new UserAccountRParam();
        convertUser(kParam.getUser(), rParam);
        rParam.setAccount(convertAccount(kParam.getAccount()));
        rParam.setPerson(convertPerson(kParam.getPerson()));
        rParam.setUserAuth(convertUserAuth(kParam.getUserAuth()));
        rParam.setAccountRole(convertAccountRole(kParam.getAccountRole()));
        return rParam;
    }

    private static void convertUser(UserKParam kParam, UserAccountRParam rParam) {
        if (kParam == null) {
            return;
        }
        rParam.setIdList(kParam.getUserIdList());
        rParam.setUserNoList(kParam.getUserNoList());
        rParam.setUserName(kParam.getUserName());
        rParam.setStatus(kParam.getStatus());
    }

    private static AccountRParam convertAccount(AccountKParam kParam) {
        if (kParam == null) {
            return null;
        }
        AccountRParam rParam = new AccountRParam();
        rParam.setAccountIdList(kParam.getAccountIdList());
        rParam.setChannelList(kParam.getChannelList());
        rParam.setStatus(kParam.getStatus());
        return rParam;
    }

    private static PersonRParam convertPerson(PersonKParam kParam) {
        if (kParam == null) {
            return null;
        }
        PersonRParam rParam = new PersonRParam();
        rParam.setPersonIdList(kParam.getPersonIdList());
        rParam.setPersonNoList(kParam.getPersonNoList());
        rParam.setRealName(kParam.getRealName());
        rParam.setNickName(kParam.getNickName());
        rParam.setGender(kParam.getGender());
        rParam.setPhoneNumber(kParam.getPhoneNumber());
        rParam.setEmail(kParam.getEmail());
        return rParam;
    }

    private static UserAuthRParam convertUserAuth(UserAuthKParam kParam) {
        if (kParam == null) {
            return null;
        }
        UserAuthRParam rParam = new UserAuthRParam();
        rParam.setAuthType(kParam.getAuthType());
        rParam.setAuthKeyList(kParam.getAuthKey());
        rParam.setAuthKeyType(kParam.getAuthKeyType());
        rParam.setStatus(kParam.getStatus());
        return rParam;
    }

    private static AccountRoleRParam convertAccountRole(AccountRoleKParam kParam) {
        if (kParam == null) {
            return null;
        }
        AccountRoleRParam rParam = new AccountRoleRParam();
        rParam.setRoleIdList(kParam.getRoleIdList());
        rParam.setRoleCategoryList(kParam.getRoleCategoryList());
        rParam.setStatus(kParam.getStatus());
        return rParam;
    }
}
