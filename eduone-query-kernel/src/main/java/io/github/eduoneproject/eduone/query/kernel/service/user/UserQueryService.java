package io.github.eduoneproject.eduone.query.kernel.service.user;

import io.github.eduoneproject.eduone.common.domain.DataPage;
import io.github.eduoneproject.eduone.query.kernel.repository.user.param.UserSortParam;
import io.github.eduoneproject.eduone.query.kernel.service.user.model.UserModel;
import io.github.eduoneproject.eduone.query.kernel.service.user.param.UserKParam;

import java.util.List;

/**
 * 用户信息查询接口服务
 *
 * @author summerain0
 */
public interface UserQueryService {
    /**
     * 分页查询用户信息
     *
     * @param page     分页参数
     * @param param    查询条件
     * @param sortList 排序条件
     * @return 用户信息分页列表
     */
    DataPage<UserModel> pageUserList(DataPage<?> page, UserKParam param, List<UserSortParam> sortList);
}
