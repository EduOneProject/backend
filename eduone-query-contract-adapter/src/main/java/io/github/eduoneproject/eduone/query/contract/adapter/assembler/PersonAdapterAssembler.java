package io.github.eduoneproject.eduone.query.contract.adapter.assembler;

import io.github.eduoneproject.eduone.query.contract.view.PersonView;
import io.github.eduoneproject.eduone.query.kernel.service.useraccount.model.PersonModel;

/**
 * 人员信息模型组装器
 *
 * @author summerain0
 */
public class PersonAdapterAssembler {
    public static PersonView assemble(PersonModel model) {
        if (model == null) {
            return null;
        }
        PersonView view = new PersonView();
        view.setId(model.getId());
        view.setPersonNo(model.getPersonNo());
        view.setRealName(model.getRealName());
        view.setNickName(model.getNickName());
        view.setIdCardType(model.getIdCardType());
        view.setIdCard(model.getIdCard());
        view.setGender(model.getGender());
        view.setPhoneNumber(model.getPhoneNumber());
        view.setEmail(model.getEmail());
        view.setRemark(model.getRemark());
        view.setCreateUserId(model.getCreateUserId());
        view.setCreateTime(model.getCreateTime());
        view.setUpdateUserId(model.getUpdateUserId());
        view.setUpdateTime(model.getUpdateTime());
        return view;
    }
}
