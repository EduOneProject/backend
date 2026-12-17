package io.github.eduoneproject.eduone.query.kernel.service.useraccount.utils;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.github.eduoneproject.eduone.common.domain.DataPage;
import io.github.eduoneproject.eduone.query.common.converter.CommonConverter;
import io.github.eduoneproject.eduone.query.kernel.repository.person.PersonQueryRepository;
import io.github.eduoneproject.eduone.query.kernel.repository.person.dto.PersonDto;
import io.github.eduoneproject.eduone.query.kernel.repository.person.param.PersonRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.user.dto.UserDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.AccountRoleQueryRepository;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.UserAccountQueryRepository;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.AccountDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.AccountRoleDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.UserAuthDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.AccountRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.AccountRoleRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAuthRParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.assembler.*;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.*;
import lombok.RequiredArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * 用户账号模型批量组装组件
 *
 * @author summerain0
 */
@Component
@RequiredArgsConstructor
public class UserAccountModelEnricher {
    private final UserAccountQueryRepository userAccountQueryRepository;
    private final PersonQueryRepository personQueryRepository;
    private final AccountRoleQueryRepository accountRoleQueryRepository;

    /**
     * 组装用户账号分页模型
     *
     * @param userDtoPage 用户分页数据
     * @return 用户账号分页模型
     */
    public DataPage<UserAccountModel> assemblePage(Page<UserDto> userDtoPage) {
        if (userDtoPage == null) {
            return null;
        }
        List<UserDto> userDtoList = userDtoPage.getRecords();
        if (CollectionUtils.isEmpty(userDtoList)) {
            return CommonConverter.convert(userDtoPage, dto -> UserAccountAssembler.assemble(
                    dto, Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap(), Collections.emptyMap()
            ));
        }

        List<String> userIdList = userDtoList.stream()
                .map(UserDto::getId)
                .filter(StringUtils::isNotBlank)
                .distinct()
                .toList();
        Map<String, AccountModel> accountMap = listAccountModelMap(userIdList);
        Map<String, PersonModel> personMap = listPersonModelMap(userDtoList);
        Map<String, List<UserAuthModel>> userAuthMap = listUserAuthModelMap(userIdList);
        Map<String, List<AccountRoleModel>> accountRoleMap = listAccountRoleModelMap(accountMap);
        return CommonConverter.convert(userDtoPage, userDto -> UserAccountAssembler.assemble(
                userDto, accountMap, personMap, userAuthMap, accountRoleMap
        ));
    }

    /**
     * 批量查询用户账户并转换为用户ID映射
     *
     * @param userIdList 用户ID列表
     * @return 用户ID到账户模型的映射
     */
    private Map<String, AccountModel> listAccountModelMap(List<String> userIdList) {
        if (CollectionUtils.isEmpty(userIdList)) {
            return Collections.emptyMap();
        }
        AccountRParam param = new AccountRParam();
        param.setUserIdList(userIdList);
        List<AccountDto> dtoList = userAccountQueryRepository.listAccount(param);
        return CommonConverter.convert(dtoList, AccountAssembler::assemble).stream()
                .filter(model -> model != null && StringUtils.isNotBlank(model.getUserId()))
                .collect(Collectors.toMap(AccountModel::getUserId, Function.identity(), (existing, replacement) -> existing));
    }

    /**
     * 批量查询人员并转换为人员ID映射
     *
     * @param userDtoList 用户列表
     * @return 人员ID到人员模型的映射
     */
    private Map<String, PersonModel> listPersonModelMap(List<UserDto> userDtoList) {
        List<String> personIdList = userDtoList.stream()
                .map(UserDto::getPersonId)
                .filter(StringUtils::isNotBlank)
                .distinct()
                .toList();
        if (CollectionUtils.isEmpty(personIdList)) {
            return Collections.emptyMap();
        }
        PersonRParam param = new PersonRParam();
        param.setPersonIdList(personIdList);
        List<PersonDto> dtoList = personQueryRepository.listPerson(param);
        return CommonConverter.convert(dtoList, PersonAssembler::assemble).stream()
                .filter(model -> model != null && StringUtils.isNotBlank(model.getId()))
                .collect(Collectors.toMap(PersonModel::getId, Function.identity(), (existing, replacement) -> existing));
    }

    /**
     * 批量查询用户认证信息并按用户ID分组
     *
     * @param userIdList 用户ID列表
     * @return 用户ID到认证模型列表的映射
     */
    private Map<String, List<UserAuthModel>> listUserAuthModelMap(List<String> userIdList) {
        if (CollectionUtils.isEmpty(userIdList)) {
            return Collections.emptyMap();
        }
        UserAuthRParam param = new UserAuthRParam();
        param.setUserIdList(userIdList);
        List<UserAuthDto> dtoList = userAccountQueryRepository.listUserAuth(param);
        return CommonConverter.convert(dtoList, UserAuthAssembler::assemble).stream()
                .filter(model -> model != null && StringUtils.isNotBlank(model.getUserId()))
                .collect(Collectors.groupingBy(UserAuthModel::getUserId));
    }

    /**
     * 批量查询账号角色信息并按账号ID分组
     *
     * @param accountMap 账户模型映射
     * @return 账号ID到账号角色模型列表的映射
     */
    private Map<String, List<AccountRoleModel>> listAccountRoleModelMap(Map<String, AccountModel> accountMap) {
        List<String> accountIdList = accountMap.values().stream()
                .map(AccountModel::getId)
                .filter(StringUtils::isNotBlank)
                .distinct()
                .toList();
        if (CollectionUtils.isEmpty(accountIdList)) {
            return Collections.emptyMap();
        }
        AccountRoleRParam param = new AccountRoleRParam();
        param.setAccountIdList(accountIdList);
        List<AccountRoleDto> dtoList = accountRoleQueryRepository.listAccountRole(param);
        return CommonConverter.convert(dtoList, AccountRoleAssembler::assemble).stream()
                .filter(Objects::nonNull)
                .filter(model -> StringUtils.isNotBlank(model.getAccountId()))
                .collect(Collectors.groupingBy(AccountRoleModel::getAccountId));
    }
}
