package io.github.eduoneproject.eduone.business.kernel.appservice;

import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ApplyUserAccountDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.ApplyUserAccountResultDto;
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
     * @return 申请用户账号结果
     */
    ApplyUserAccountResultDto applyUserAccount(ApplyUserAccountDto dto);

    /**
     * 修改密码
     * <p>更新该用户所有认证方式的密码</p>
     *
     * @param dto 修改密码参数
     */
    void changePassword(ChangePasswordDto dto);

    /**
     * 启用账户
     *
     * @param accountId 账户ID
     */
    void enableAccount(String accountId);

    /**
     * 停用账户
     * <p>停用后该账户无法登录</p>
     *
     * @param accountId 账户ID
     */
    void disableAccount(String accountId);

    /**
     * 启用用户
     * <p>不同步启用该用户的账户，账户需人工单独启用</p>
     *
     * @param userId 用户ID
     */
    void enableUser(String userId);

    /**
     * 停用用户
     * <p>同步停用该用户的所有账户</p>
     *
     * @param userId 用户ID
     */
    void disableUser(String userId);
}
