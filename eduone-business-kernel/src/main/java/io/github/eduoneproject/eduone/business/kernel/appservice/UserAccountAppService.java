package io.github.eduoneproject.eduone.business.kernel.appservice;

import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ApplyUserAccountDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ChangePasswordDto;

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

    /**
     * 修改密码
     * <p>更新该用户所有认证方式的密码</p>
     *
     * @param dto 修改密码参数
     */
    void changePassword(ChangePasswordDto dto);
}
