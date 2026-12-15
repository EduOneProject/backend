package io.github.eduoneproject.eduone.query.contract;

import io.github.eduoneproject.eduone.query.contract.view.AccountView;
import io.github.eduoneproject.eduone.query.contract.view.UserAuthView;
import io.github.eduoneproject.eduone.query.contract.view.UserView;

import java.util.List;

/**
 * 用户账户信息查询接口
 *
 * @author summerain0
 */
public interface UserAccountQueryApi {
    /**
     * 根据认证标识获取唯一用户认证信息
     *
     * @param authKey 认证标识
     * @return 用户认证信息
     */
    UserAuthView getUniqueUserAuthInfo(String authKey);

    /**
     * 根据用户ID获取用户认证信息列表
     *
     * @param userId 用户ID
     * @return 用户认证信息列表
     */
    List<UserAuthView> listUserAuthInfoByUserId(String userId);

    /**
     * 根据账户ID获取账户信息
     *
     * @param accountId 账户ID
     * @return 账户信息
     */
    AccountView getAccountInfoById(String accountId);

    /**
     * 根据用户ID获取账户信息
     *
     * @param userId 用户ID
     * @return 账户信息
     */
    AccountView getAccountInfoByUserId(String userId);

    /**
     * 根据用户ID获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    UserView getUserInfoById(String userId);
}
