package io.github.eduoneproject.eduone.query.contract.adapter.impl;

import io.github.eduoneproject.eduone.query.common.converter.CommonConverter;
import io.github.eduoneproject.eduone.query.contract.UserAccountQueryApi;
import io.github.eduoneproject.eduone.query.contract.adapter.assembler.AccountAdapterAssembler;
import io.github.eduoneproject.eduone.query.contract.adapter.assembler.PersonAdapterAssembler;
import io.github.eduoneproject.eduone.query.contract.adapter.assembler.UserAdapterAssembler;
import io.github.eduoneproject.eduone.query.contract.adapter.assembler.UserAuthAdapterAssembler;
import io.github.eduoneproject.eduone.query.contract.view.AccountView;
import io.github.eduoneproject.eduone.query.contract.view.PersonView;
import io.github.eduoneproject.eduone.query.contract.view.UserAuthView;
import io.github.eduoneproject.eduone.query.contract.view.UserView;
import io.github.eduoneproject.eduone.query.kernel.service.user.model.UserModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.UserAccountQueryService;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.AccountModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.PersonModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAuthModel;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * 用户账户信息接口实现类
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Service
public class UserAccountQueryApiImpl implements UserAccountQueryApi {
    private final UserAccountQueryService userAccountQueryService;

    @Override
    public UserAuthView getUniqueUserAuthInfo(String authKey) {
        if (StringUtils.isBlank(authKey)) {
            return null;
        }
        UserAuthModel model = userAccountQueryService.getUniqueUserAuthInfo(authKey);
        return UserAuthAdapterAssembler.assemble(model);
    }

    @Override
    public List<UserAuthView> listUserAuthInfoByUserId(String userId) {
        if (StringUtils.isBlank(userId)) {
            return Collections.emptyList();
        }
        List<UserAuthModel> modelList = userAccountQueryService.listUserAuthInfoByUserId(userId);
        if (modelList == null || modelList.isEmpty()) {
            return Collections.emptyList();
        }
        return CommonConverter.convert(modelList, UserAuthAdapterAssembler::assemble);
    }

    @Override
    public AccountView getAccountInfoById(String accountId) {
        if (StringUtils.isBlank(accountId)) {
            return null;
        }
        AccountModel model = userAccountQueryService.getAccountInfo(accountId);
        return AccountAdapterAssembler.assemble(model);
    }

    @Override
    public AccountView getAccountInfoByUserId(String userId) {
        if (StringUtils.isBlank(userId)) {
            return null;
        }
        AccountModel model = userAccountQueryService.getAccountInfoByUserId(userId);
        return AccountAdapterAssembler.assemble(model);
    }

    @Override
    public UserView getUserInfoById(String userId) {
        if (StringUtils.isBlank(userId)) {
            return null;
        }
        UserModel model = userAccountQueryService.getUserInfo(userId);
        return UserAdapterAssembler.assemble(model);
    }

    @Override
    public PersonView getUniquePersonInfoByIdCard(String idCardType, String idCard) {
        if (StringUtils.isBlank(idCardType) || StringUtils.isBlank(idCard)) {
            return null;
        }
        PersonModel model = userAccountQueryService.getUniquePersonInfoByIdCard(idCardType, idCard);
        return PersonAdapterAssembler.assemble(model);
    }

    @Override
    public PersonView getUniquePersonInfoByPhoneNumber(String phoneNumber) {
        if (StringUtils.isBlank(phoneNumber)) {
            return null;
        }
        PersonModel model = userAccountQueryService.getUniquePersonInfoByPhoneNumber(phoneNumber);
        return PersonAdapterAssembler.assemble(model);
    }
}
