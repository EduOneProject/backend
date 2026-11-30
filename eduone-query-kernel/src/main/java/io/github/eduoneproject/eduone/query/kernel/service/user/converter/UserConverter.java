package io.github.eduoneproject.eduone.query.kernel.service.user.converter;

import io.github.eduoneproject.eduone.query.kernel.repository.user.param.UserRParam;
import io.github.eduoneproject.eduone.query.kernel.service.user.param.UserKParam;

/**
 * 用户模型转换器
 *
 * @author summerain0
 */
public class UserConverter {
    public static UserRParam convert(UserKParam kParam) {
        if (kParam == null) {
            return new UserRParam();
        }
        UserRParam rParam = new UserRParam();
        rParam.setIdList(kParam.getIdList());
        rParam.setPersonId(kParam.getPersonId());
        rParam.setUserNo(kParam.getUserNo());
        rParam.setUserName(kParam.getUserName());
        rParam.setUserType(kParam.getUserType());
        rParam.setStatus(kParam.getStatus());
        return rParam;
    }
}
