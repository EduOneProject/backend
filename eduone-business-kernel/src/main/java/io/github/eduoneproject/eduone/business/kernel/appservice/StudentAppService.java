package io.github.eduoneproject.eduone.business.kernel.appservice;

import io.github.eduoneproject.eduone.business.kernel.appservice.dto.StudentRegisterDto;
import io.github.eduoneproject.eduone.business.kernel.appservice.dto.StudentRegisterResultDto;

/**
 * 学员业务类
 *
 * @author summerain0
 */
public interface StudentAppService {
    /**
     * 学员注册
     *
     * @param dto 学员注册参数
     * @return 学员注册结果
     */
    StudentRegisterResultDto studentRegister(StudentRegisterDto dto);
}
