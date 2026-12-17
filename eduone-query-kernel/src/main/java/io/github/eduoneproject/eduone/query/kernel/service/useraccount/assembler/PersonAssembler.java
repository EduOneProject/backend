package io.github.eduoneproject.eduone.query.kernel.service.useraccount.assembler;

import io.github.eduoneproject.eduone.query.kernel.repository.person.dto.PersonDto;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.PersonModel;

/**
 * 人员信息模型组装器
 *
 * @author summerain0
 */
public class PersonAssembler {
    public static PersonModel assemble(PersonDto dto) {
        if (dto == null) {
            return null;
        }
        PersonModel model = new PersonModel();
        model.setId(dto.getId());
        model.setPersonNo(dto.getPersonNo());
        model.setRealName(dto.getRealName());
        model.setNickName(dto.getNickName());
        model.setIdCardType(dto.getIdCardType());
        model.setIdCard(dto.getIdCard());
        model.setGender(dto.getGender());
        model.setPhoneNumber(dto.getPhoneNumber());
        model.setEmail(dto.getEmail());
        model.setRemark(dto.getRemark());
        model.setCreateUserId(dto.getCreateUserId());
        model.setCreateTime(dto.getCreateTime());
        model.setUpdateUserId(dto.getUpdateUserId());
        model.setUpdateTime(dto.getUpdateTime());
        return model;
    }
}
