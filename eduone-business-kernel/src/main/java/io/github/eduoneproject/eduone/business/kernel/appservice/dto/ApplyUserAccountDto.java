package io.github.eduoneproject.eduone.business.kernel.appservice.dto;

import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.AccountInfoDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.AccountRoleInfoDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.PersonInfoDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.UserAuthInfoDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.nested.UserInfoDto;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * 申请用户账号参数
 *
 * @author summerain0
 */
@Data
public class ApplyUserAccountDto implements Serializable {
    /**
     * 人员信息
     */
    private PersonInfoDto personInfo;

    /**
     * 用户信息
     */
    private UserInfoDto userInfo;

    /**
     * 用户认证信息列表
     */
    private List<UserAuthInfoDto> userAuthInfoList;

    /**
     * 账号信息
     */
    private AccountInfoDto accountInfo;

    /**
     * 账号角色信息列表
     */
    private List<AccountRoleInfoDto> accountRoleInfoList;
}
