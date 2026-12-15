package io.github.eduoneproject.eduone.query.kernel.service.role;

import io.github.eduoneproject.eduone.common.domain.DataPage;
import io.github.eduoneproject.eduone.query.kernel.repository.role.param.RoleSortParam;
import io.github.eduoneproject.eduone.query.kernel.service.role.model.RoleModel;
import io.github.eduoneproject.eduone.query.kernel.service.role.param.RoleKParam;

import java.util.List;

/**
 * 角色查询接口
 *
 * @author summerain0
 */
public interface RoleQueryService {
    /**
     * 查询角色
     *
     * @param param    查询参数
     * @param sortList 排序参数
     * @return 角色列表
     */
    List<RoleModel> listRole(RoleKParam param, List<RoleSortParam> sortList);

    /**
     * 分页查询角色
     *
     * @param page     分页参数
     * @param param    查询参数
     * @param sortList 排序参数
     * @return 角色列表
     */
    DataPage<RoleModel> pageRole(DataPage<?> page, RoleKParam param, List<RoleSortParam> sortList);
}
