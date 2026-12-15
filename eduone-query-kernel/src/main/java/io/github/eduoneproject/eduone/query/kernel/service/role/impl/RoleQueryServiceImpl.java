package io.github.eduoneproject.eduone.query.kernel.service.role.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import io.github.eduoneproject.eduone.common.domain.DataPage;
import io.github.eduoneproject.eduone.query.common.converter.CommonConverter;
import io.github.eduoneproject.eduone.query.kernel.repository.role.RoleQueryRepository;
import io.github.eduoneproject.eduone.query.kernel.repository.role.dto.RoleDto;
import io.github.eduoneproject.eduone.query.kernel.repository.role.param.RoleRParam;
import io.github.eduoneproject.eduone.query.kernel.repository.role.param.RoleSortParam;
import io.github.eduoneproject.eduone.query.kernel.scope.ScopeInjector;
import io.github.eduoneproject.eduone.query.kernel.service.role.RoleQueryService;
import io.github.eduoneproject.eduone.query.kernel.service.role.assembler.RoleAssembler;
import io.github.eduoneproject.eduone.query.kernel.service.role.converter.RoleConverter;
import io.github.eduoneproject.eduone.query.kernel.service.role.model.RoleModel;
import io.github.eduoneproject.eduone.query.kernel.service.role.param.RoleKParam;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 角色查询接口实现类
 *
 * @author summerain0
 */
@Service
@RequiredArgsConstructor
public class RoleQueryServiceImpl implements RoleQueryService {
    private final RoleQueryRepository roleQueryRepository;
    private final ScopeInjector scopeInjector;

    @Override
    public List<RoleModel> listRole(RoleKParam param, List<RoleSortParam> sortList) {
        RoleRParam rParam = scopeInjector.inject(RoleConverter.convert(param));
        List<RoleDto> dtoList = roleQueryRepository.selectList(rParam, sortList);
        return CommonConverter.convert(dtoList, RoleAssembler::assemble);
    }

    @Override
    public DataPage<RoleModel> pageRole(DataPage<?> page, RoleKParam param, List<RoleSortParam> sortList) {
        IPage<RoleDto> convertPage = CommonConverter.convert2IPage(page);
        RoleRParam rParam = scopeInjector.inject(RoleConverter.convert(param));
        Page<RoleDto> dtoPage = roleQueryRepository.selectList(convertPage, rParam, sortList);
        return CommonConverter.convert(dtoPage, RoleAssembler::assemble);
    }
}
