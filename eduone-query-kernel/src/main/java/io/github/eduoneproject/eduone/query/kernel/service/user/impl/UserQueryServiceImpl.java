package io.github.eduoneproject.eduone.query.kernel.service.user.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.github.eduoneproject.eduone.common.domain.DataPage;
import io.github.eduoneproject.eduone.query.common.converter.CommonConverter;
import io.github.eduoneproject.eduone.query.kernel.repository.user.UserQueryRepository;
import io.github.eduoneproject.eduone.query.kernel.repository.user.dto.UserDto;
import io.github.eduoneproject.eduone.query.kernel.repository.user.param.UserRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.user.param.UserSortParam;
import io.github.eduoneproject.eduone.query.kernel.scope.ScopeInjector;
import io.github.eduoneproject.eduone.query.kernel.service.user.UserQueryService;
import io.github.eduoneproject.eduone.query.kernel.service.user.assembler.UserAssembler;
import io.github.eduoneproject.eduone.query.kernel.service.user.converter.UserConverter;
import io.github.eduoneproject.eduone.query.kernel.service.user.model.UserModel;
import io.github.eduoneproject.eduone.query.kernel.service.user.param.UserKParam;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 用户信息查询接口实现类
 *
 * @author summerain0
 */
@Service
@RequiredArgsConstructor
public class UserQueryServiceImpl implements UserQueryService {
    private final UserQueryRepository userQueryRepository;
    private final ScopeInjector scopeInjector;

    @Override
    public DataPage<UserModel> pageUserList(DataPage<?> page, UserKParam param, List<UserSortParam> sortList) {
        IPage<UserDto> convertPage = CommonConverter.convert2IPage(page);
        UserRParam rParam = scopeInjector.inject(UserConverter.convert(param));
        Page<UserDto> dtoPage = userQueryRepository.pageUserList(convertPage, rParam, sortList);
        return CommonConverter.convert(dtoPage, UserAssembler::assemble);
    }
}
