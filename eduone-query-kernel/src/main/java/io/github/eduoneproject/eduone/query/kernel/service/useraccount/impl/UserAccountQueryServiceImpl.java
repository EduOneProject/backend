package io.github.eduoneproject.eduone.query.kernel.service.useraccount.impl;

import io.github.eduoneproject.eduone.query.common.converter.CommonConverter;
import io.github.eduoneproject.eduone.query.kernel.repository.user.UserQueryRepository;
import io.github.eduoneproject.eduone.query.kernel.repository.user.dto.UserDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.UserAccountQueryRepository;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.AccountDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.UserAuthDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAuthRParam;
import io.github.eduoneproject.eduone.query.kernel.service.user.assembler.UserAssembler;
import io.github.eduoneproject.eduone.query.kernel.service.user.model.UserModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.UserAccountQueryService;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.assembler.AccountAssembler;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.assembler.UserAuthAssembler;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.AccountModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAuthModel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

/**
 * 用户账户信息查询接口服务实现类
 *
 * @author summerain0
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class UserAccountQueryServiceImpl implements UserAccountQueryService {
    private final UserAccountQueryRepository userAccountQueryRepository;
    private final UserQueryRepository userQueryRepository;

    @Override
    public UserAuthModel getUniqueUserAuthInfo(String authKey) {
        if (StringUtils.isBlank(authKey)) {
            return null;
        }
        UserAuthRParam userAuthRParam = new UserAuthRParam();
        userAuthRParam.setAuthKey(authKey);
        List<UserAuthDto> dtoList = userAccountQueryRepository.listUserAuth(userAuthRParam);
        if (CollectionUtils.isEmpty(dtoList)) {
            return null;
        }
        if (dtoList.size() > 1) {
            log.error("用户认证信息重复，authKey：{}", authKey);
            throw new RuntimeException("用户认证信息重复");
        }
        UserAuthDto dto = dtoList.getFirst();
        return UserAuthAssembler.assemble(dto);
    }

    @Override
    public List<UserAuthModel> listUserAuthInfoByUserId(String userId) {
        if (StringUtils.isBlank(userId)) {
            return Collections.emptyList();
        }
        UserAuthRParam userAuthRParam = new UserAuthRParam();
        userAuthRParam.setUserIdList(Collections.singletonList(userId));
        List<UserAuthDto> dtoList = userAccountQueryRepository.listUserAuth(userAuthRParam);
        if (CollectionUtils.isEmpty(dtoList)) {
            return Collections.emptyList();
        }
        return CommonConverter.convert(dtoList, UserAuthAssembler::assemble);
    }

    @Override
    public AccountModel getAccountInfo(String accountId) {
        if (StringUtils.isBlank(accountId)) {
            return null;
        }
        AccountDto accountDto = userAccountQueryRepository.getAccountInfoById(accountId);
        return AccountAssembler.assemble(accountDto);
    }

    @Override
    public AccountModel getAccountInfoByUserId(String userId) {
        if (StringUtils.isBlank(userId)) {
            return null;
        }
        AccountDto accountDto = userAccountQueryRepository.getAccountInfoByUserId(userId);
        return AccountAssembler.assemble(accountDto);
    }

    @Override
    public UserModel getUserInfo(String userId) {
        if (StringUtils.isBlank(userId)) {
            return null;
        }
        UserDto userDto = userQueryRepository.getUserInfoById(userId);
        return UserAssembler.assemble(userDto);
    }
}
