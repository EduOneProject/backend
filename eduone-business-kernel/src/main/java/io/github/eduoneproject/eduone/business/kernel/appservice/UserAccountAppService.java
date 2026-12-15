package io.github.eduoneproject.eduone.business.kernel.appservice;

import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ApplyUserAccountDto;

/**
 * 用户账号业务类
 *
 * @author summerain0
 */
public interface UserAccountAppService {
    /**
     * 申请用户账号
     *
     * @param dto 申请用户账号参数
     */
    void applyUserAccount(ApplyUserAccountDto dto);
}