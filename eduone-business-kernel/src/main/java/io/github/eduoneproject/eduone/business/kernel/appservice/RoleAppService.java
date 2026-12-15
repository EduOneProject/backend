package io.github.eduoneproject.eduone.business.kernel.appservice;

import io.github.eduoneproject.eduone.business.kernel.appservice.dto.CreateRoleDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.UpdateRoleDto;

/**
 * 角色业务类
 *
 * @author summerain0
 */
public interface RoleAppService {
    /**
     * 创建角色
     *
     * @param dto 创建角色参数
     * @return 角色ID
     */
    String createRole(CreateRoleDto dto);

    /**
     * 更新角色
     *
     * @param dto 更新角色参数
     */
    void updateRole(UpdateRoleDto dto);

    /**
     * 删除角色
     *
     * @param id 角色ID
     */
    void deleteRole(String id);

    /**
     * 启用角色
     *
     * @param id 角色ID
     */
    void enableRole(String id);

    /**
     * 停用角色
     *
     * @param id 角色ID
     */
    void disableRole(String id);
}
