package io.github.eduoneproject.eduone.business.gateway.resolver;

import io.github.eduoneproject.eduone.business.gateway.request.StudentRegisterRequest;
import io.github.eduoneproject.eduone.business.gateway.response.CommonBusinessResponse;
import io.github.eduoneproject.eduone.business.gateway.response.StudentRegisterResponse;
import io.github.eduoneproject.eduone.business.kernel.appservice.StudentAppService;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.StudentRegisterDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.StudentRegisterResultDto;
import io.github.eduoneproject.eduone.common.annotation.OptionalLogin;
import io.github.eduoneproject.eduone.common.consts.CommonExceptionCode;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

/**
 * 学员接口
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Controller
public class StudentMutationResolver {
    private final StudentAppService studentAppService;

    /**
     * 学员注册
     *
     * @param request 注册请求体
     * @return 注册结果
     */
    @OptionalLogin
    @MutationMapping
    public CommonBusinessResponse<StudentRegisterResponse> studentRegister(@Argument @Valid StudentRegisterRequest request) {
        if (request == null) {
            return CommonBusinessResponse.failure(CommonExceptionCode.PARAM_REQUIRED, "注册请求体不能为空");
        }

        StudentRegisterDto dto = new StudentRegisterDto();
        dto.setRegisterChannel(request.getRegisterChannel());
        dto.setAuthPassword(request.getAuthPassword());
        dto.setIdCardType(request.getIdCardType());
        dto.setIdCard(request.getIdCard());
        dto.setName(request.getName());
        dto.setGender(request.getGender());
        dto.setPhone(request.getPhone());

        StudentRegisterResultDto result = studentAppService.studentRegister(dto);

        StudentRegisterResponse response = new StudentRegisterResponse();
        response.setPersonId(result.getPersonId());
        response.setUserId(result.getUserId());
        response.setAccountId(result.getAccountId());
        return CommonBusinessResponse.success(response);
    }
}
