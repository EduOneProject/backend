package io.github.eduoneproject.eduone.query.gateway.resolver;

import io.github.eduoneproject.eduone.common.domain.DataPage;
import io.github.eduoneproject.eduone.query.common.converter.CommonConverter;
import io.github.eduoneproject.eduone.query.gateway.assembler.RoleGatewayAssembler;
import io.github.eduoneproject.eduone.query.gateway.converter.CommonQueryGatewayConverter;
import io.github.eduoneproject.eduone.query.gateway.converter.RoleGatewayConverter;
import io.github.eduoneproject.eduone.query.gateway.request.PageRequest;
import io.github.eduoneproject.eduone.query.gateway.request.role.RoleRequest;
import io.github.eduoneproject.eduone.query.gateway.request.role.RoleSortRequest;
import io.github.eduoneproject.eduone.query.gateway.response.role.RoleResponse;
import io.github.eduoneproject.eduone.query.kernel.repository.role.param.RoleSortParam;
import io.github.eduoneproject.eduone.query.kernel.service.role.RoleQueryService;
import io.github.eduoneproject.eduone.query.kernel.service.role.model.RoleModel;
import io.github.eduoneproject.eduone.query.kernel.service.role.param.RoleKParam;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * 角色查询接口
 *
 * @author summerain0
 */
@Controller
@RequiredArgsConstructor
public class RoleQueryResolver {
    private final RoleQueryService roleQueryService;

    /**
     * 查询角色
     *
     * @param request  查询参数
     * @param sortList 排序参数
     * @return 角色列表
     */
    @QueryMapping
    public List<RoleResponse> listRole(@Argument RoleRequest request, @Argument List<RoleSortRequest> sortList) {
        RoleKParam param = RoleGatewayConverter.convert(request);
        List<RoleSortParam> sortParamList = CommonConverter.convert(sortList, RoleGatewayConverter::convert);
        List<RoleModel> modelList = roleQueryService.listRole(param, sortParamList);
        return CommonConverter.convert(modelList, RoleGatewayAssembler::assemble);
    }

    /**
     * 分页查询角色
     *
     * @param page     分页参数
     * @param request  查询参数
     * @param sortList 排序参数
     * @return 角色列表
     */
    @QueryMapping
    public DataPage<RoleResponse> pageRole(@Argument PageRequest page, @Argument RoleRequest request, @Argument List<RoleSortRequest> sortList) {
        RoleKParam param = RoleGatewayConverter.convert(request);
        List<RoleSortParam> sortParamList = CommonConverter.convert(sortList, RoleGatewayConverter::convert);
        DataPage<RoleModel> modelPage = roleQueryService.pageRole(CommonQueryGatewayConverter.convert(page), param, sortParamList);
        return CommonConverter.convert(modelPage, RoleGatewayAssembler::assemble);
    }
}
