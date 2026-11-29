package io.github.eduoneproject.eduone.query.kernel.repository.scope;

import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 账号数据权限查询仓储层
 *
 * @author summerain0
 */
@Mapper
public interface AccountRoleScopeRepository {
    /**
     * 查询账号所持有角色的数据范围类型
     *
     * @param accountId 账号ID
     * @return 数据范围类型列表
     */
    List<String> listRoleDataScope(String accountId);
}
