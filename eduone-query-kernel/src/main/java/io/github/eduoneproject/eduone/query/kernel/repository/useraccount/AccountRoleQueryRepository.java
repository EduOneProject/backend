package io.github.eduoneproject.eduone.query.kernel.repository.useraccount;

import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.dto.AccountRoleDto;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.AccountRoleRParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 账号角色信息查询仓储层
 *
 * @author summerain0
 */
@Mapper
public interface AccountRoleQueryRepository {
    /**
     * 查询账号角色列表
     *
     * @param param 查询条件
     * @return 账号角色列表
     */
    List<AccountRoleDto> listAccountRole(AccountRoleRParam param);
}
