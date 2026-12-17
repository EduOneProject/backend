package io.github.eduoneproject.eduone.query.kernel.repository.person;

import io.github.eduoneproject.eduone.query.kernel.repository.person.dto.PersonDto;
import io.github.eduoneproject.eduone.query.kernel.repository.person.param.PersonRParam;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

/**
 * 人员信息查询仓储层
 *
 * @author summerain0
 */
@Mapper
public interface PersonQueryRepository {
    /**
     * 查询人员列表
     *
     * @param param 查询条件
     * @return 人员列表
     */
    List<PersonDto> listPerson(PersonRParam param);
}
