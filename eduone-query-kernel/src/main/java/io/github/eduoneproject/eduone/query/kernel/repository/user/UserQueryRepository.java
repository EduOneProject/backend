package io.github.eduoneproject.eduone.query.kernel.repository.user;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.github.eduoneproject.eduone.query.kernel.repository.user.dto.UserDto;
import io.github.eduoneproject.eduone.query.kernel.repository.user.param.UserRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.user.param.UserSortParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 用户信息查询仓储层
 *
 * @author summerain0
 */
@Mapper
public interface UserQueryRepository {
    /**
     * 分页获取用户列表
     *
     * @param page     分页参数
     * @param param    查询条件
     * @param sortList 排序条件
     * @return 用户分页列表
     */
    Page<UserDto> pageUserList(IPage<UserDto> page, UserRParam param, List<UserSortParam> sortList);

    /**
     * 根据用户ID查询用户信息
     *
     * @param id 用户ID
     * @return 用户信息
     */
    UserDto getUserInfoById(String id);
}
