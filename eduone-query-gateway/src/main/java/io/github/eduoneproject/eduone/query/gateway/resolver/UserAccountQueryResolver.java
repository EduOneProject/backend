package io.github.eduoneproject.eduone.query.gateway.resolver;

import io.github.eduoneproject.eduone.common.domain.DataPage;
import io.github.eduoneproject.eduone.query.common.converter.CommonConverter;
import io.github.eduoneproject.eduone.query.gateway.assembler.UserAccountGatewayAssembler;
import io.github.eduoneproject.eduone.query.gateway.converter.CommonQueryGatewayConverter;
import io.github.eduoneproject.eduone.query.gateway.converter.UserAccountGatewayConverter;
import io.github.eduoneproject.eduone.query.gateway.request.PageRequest;
import io.github.eduoneproject.eduone.query.gateway.request.useraccount.UserAccountRequest;
import io.github.eduoneproject.eduone.query.gateway.request.useraccount.UserAccountSortRequest;
import io.github.eduoneproject.eduone.query.gateway.response.useraccount.UserAccountResponse;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param.UserAccountSortParam;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.UserAccountQueryService;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.UserAccountModel;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.param.UserAccountKParam;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * 用户账号查询接口
 *
 * @author summerain0
 */
@Controller
@RequiredArgsConstructor
public class UserAccountQueryResolver {
    private final UserAccountQueryService userAccountQueryService;

    /**
     * 分页查询用户账号
     *
     * @param page     分页参数
     * @param request  查询参数
     * @param sortList 排序参数
     * @return 用户账号列表
     */
    @QueryMapping
    public DataPage<UserAccountResponse> pageUserAccount(
            @Argument PageRequest page,
            @Argument UserAccountRequest request,
            @Argument List<UserAccountSortRequest> sortList
    ) {
        DataPage<?> convertPage = CommonQueryGatewayConverter.convert(page);
        UserAccountKParam param = UserAccountGatewayConverter.convert(request);
        List<UserAccountSortParam> sortParamList = CommonConverter.convert(sortList, UserAccountGatewayConverter::convert);
        DataPage<UserAccountModel> modelPage = userAccountQueryService.pageUserAccount(convertPage, param, sortParamList);
        return CommonConverter.convert(modelPage, UserAccountGatewayAssembler::assemble);
    }
}
