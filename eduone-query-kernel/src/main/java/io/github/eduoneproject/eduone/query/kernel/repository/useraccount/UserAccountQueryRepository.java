package io.github.eduoneproject.eduone.query.kernel.repository.useraccount;

import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.AccountDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.UserAuthDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.AccountRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAuthRParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用户账号信息查询数据访问层
 *
 * @author summerain0
 */
@Mapper
public interface UserAccountQueryRepository {
    /**
     * 根据条件查询用户认证信息
     *
     * @param param 查询条件
     * @return 用户认证信息列表
     */
    List<UserAuthDto> listUserAuth(UserAuthRParam param);

    /**
     * 根据条件查询账户信息
     *
     * @param param 查询条件
     * @return 账户信息列表
     */
    List<AccountDto> listAccount(AccountRParam param);

    /**
     * 根据ID查询账户信息
     *
     * @param id 账户ID
     * @return 账户信息
     */
    AccountDto getAccountInfoById(String id);

    /**
     * 根据用户ID查询账户信息
     *
     * @param userId 用户ID
     * @return 账户信息
     */
    AccountDto getAccountInfoByUserId(String userId);
}