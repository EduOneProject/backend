package io.github.eduoneproject.eduone.query.kernel.repository.role;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.github.eduoneproject.eduone.query.kernel.repository.role.dto.RoleDto;
import io.github.eduoneproject.eduone.query.kernel.repository.role.param.RoleRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.role.param.RoleSortParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 角色查询仓储层
 *
 * @author summerain0
 */
@Mapper
public interface RoleQueryRepository {
    /**
     * 查询角色列表
     *
     * @param param    查询条件
     * @param sortList 排序条件
     * @return 角色列表
     */
    List<RoleDto> selectList(RoleRParam param, List<RoleSortParam> sortList);

    /**
     * 分页获取角色列表
     *
     * @param page     分页参数
     * @param param    查询条件
     * @param sortList 排序条件
     * @return 角色分页列表
     */
    Page<RoleDto> selectList(IPage<RoleDto> page, RoleRParam param, List<RoleSortParam> sortList);
}
