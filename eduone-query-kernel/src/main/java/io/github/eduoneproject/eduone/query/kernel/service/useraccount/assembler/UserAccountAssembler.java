package io.github.eduoneproject.eduone.query.kernel.service.useraccount.assembler;

import io.github.eduoneproject.eduone.query.kernel.repository.user.dto.UserDto;
import io.github.eduoneproject.eduone.query.kernel.service.user.assembler.UserAssembler;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.*;
import org.apache.commons.collections4.MapUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * 用户账号信息模型组装器
 *
 * @author summerain0
 */
public class UserAccountAssembler {
    /**
     * 组装用户账号模型
     *
     * @param userDto        用户信息
     * @param accountMap     用户ID到账号模型的映射
     * @param personMap      人员ID到人员模型的映射
     * @param userAuthMap    用户ID到认证模型列表的映射
     * @param accountRoleMap 账号ID到账号角色模型列表的映射
     * @return 用户账号模型
     */
    public static UserAccountModel assemble(
            UserDto userDto,
            Map<String, AccountModel> accountMap,
            Map<String, PersonModel> personMap,
            Map<String, List<UserAuthModel>> userAuthMap,
            Map<String, List<AccountRoleModel>> accountRoleMap
    ) {
        if (userDto == null) {
            return null;
        }
        AccountModel account = MapUtils.getObject(accountMap, userDto.getId());
        PersonModel person = MapUtils.getObject(personMap, userDto.getPersonId());
        List<UserAuthModel> userAuthList = MapUtils.getObject(userAuthMap, userDto.getId(), new ArrayList<>());
        List<AccountRoleModel> accountRoleList = MapUtils.getObject(accountRoleMap, account.getId(), new ArrayList<>());
        UserAccountModel model = new UserAccountModel();
        model.setAccount(account);
        model.setUser(UserAssembler.assemble(userDto));
        model.setPerson(person);
        model.setUserAuthList(userAuthList);
        model.setAccountRoleList(accountRoleList);
        return model;
    }
}
