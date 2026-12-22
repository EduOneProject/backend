package io.github.eduoneproject.eduone.query.kernel.service.useraccount;

import io.github.eduoneproject.eduone.common.domain.DataPage;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAccountSortParam;
import io.github.eduoneproject.eduone.query.kernel.service.user.model.UserModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.AccountModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.PersonModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAccountModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAuthModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.UserAccountKParam;

import java.util.List;

/**
 * 用户账户信息查询接口服务
 *
 * @author summerain0
 */
public interface UserAccountQueryService {
    /**
     * 分页查询用户账号
     *
     * @param page     分页参数
     * @param param    查询条件
     * @param sortList 排序条件
     * @return 用户账号分页列表
     */
    DataPage<UserAccountModel> pageUserAccount(DataPage<?> page, UserAccountKParam param, List<UserAccountSortParam> sortList);

    /**
     * 根据认证标识获取用户认证信息
     *
     * @param authKey 认证标识
     * @return 用户认证信息
     */
    UserAuthModel getUniqueUserAuthInfo(String authKey);

    /**
     * 根据用户ID获取用户认证信息列表
     *
     * @param userId 用户ID
     * @return 用户认证信息列表
     */
    List<UserAuthModel> listUserAuthInfoByUserId(String userId);

    /**
     * 根据账户ID获取账户信息
     *
     * @param accountId 账户ID
     * @return 账户信息
     */
    AccountModel getAccountInfo(String accountId);

    /**
     * 根据用户ID获取账户信息
     *
     * @param userId 用户ID
     * @return 账户信息
     */
    AccountModel getAccountInfoByUserId(String userId);

    /**
     * 根据用户ID获取用户信息
     *
     * @param userId 用户ID
     * @return 用户信息
     */
    UserModel getUserInfo(String userId);

    /**
     * 根据证件类型和证件号获取唯一人员信息
     *
     * @param idCardType 证件类型
     * @param idCard     证件号
     * @return 人员信息
     */
    PersonModel getUniquePersonInfoByIdCard(String idCardType, String idCard);

    /**
     * 根据手机号获取唯一人员信息
     *
     * @param phoneNumber 手机号
     * @return 人员信息
     */
    PersonModel getUniquePersonInfoByPhoneNumber(String phoneNumber);
}
