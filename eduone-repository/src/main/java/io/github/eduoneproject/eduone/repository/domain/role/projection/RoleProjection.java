package io.github.eduoneproject.eduone.repository.domain.role.projection;

import io.github.eduoneproject.eduone.domain.api.role.consts.RoleStatus;
import io.github.eduoneproject.eduone.domain.api.role.event.*;
import io.github.eduoneproject.eduone.repository.domain.role.pojo.RolePO;
import io.github.eduoneproject.eduone.repository.domain.role.repository.RoleRepository;
import io.github.eduoneproject.eduone.repository.util.EventMessageUtils;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Component;

/**
 * 角色投影
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Component
public class RoleProjection {
    private final RoleRepository roleRepository;

    @EventHandler
    public void on(RoleCreatedEvent event, EventMessage<?> eventMessage) {
        RolePO entity = new RolePO();
        entity.setId(event.getId());
        entity.setRoleCode(event.getRoleCode());
        entity.setRoleName(event.getRoleName());
        entity.setRoleType(event.getRoleType());
        entity.setDataScope(event.getDataScope());
        entity.setSort(event.getSort());
        entity.setStatus(event.getStatus());
        entity.setDescription(event.getDescription());
        entity.setCreateUserId(EventMessageUtils.resolveOperatorUserId(eventMessage));
        entity.setCreateTime(event.getCreateTime());
        entity.setUpdateTime(event.getCreateTime());
        entity.setDeleted(false);
        roleRepository.insert(entity);
    }

    @EventHandler
    public void on(RoleUpdatedEvent event, EventMessage<?> eventMessage) {
        RolePO entity = new RolePO();
        entity.setId(event.getId());
        entity.setRoleCode(event.getRoleCode());
        entity.setRoleName(event.getRoleName());
        entity.setRoleType(event.getRoleType());
        entity.setDataScope(event.getDataScope());
        entity.setSort(event.getSort());
        entity.setDescription(event.getDescription());
        entity.setUpdateUserId(EventMessageUtils.resolveOperatorUserId(eventMessage));
        entity.setUpdateTime(event.getUpdateTime());
        roleRepository.updateById(entity);
    }

    @EventHandler
    public void on(RoleDeletedEvent event, EventMessage<?> eventMessage) {
        RolePO entity = new RolePO();
        entity.setId(event.getId());
        entity.setDeleted(true);
        entity.setUpdateUserId(EventMessageUtils.resolveOperatorUserId(eventMessage));
        entity.setUpdateTime(event.getDeleteTime());
        roleRepository.updateById(entity);
    }

    @EventHandler
    public void on(RoleEnabledEvent event, EventMessage<?> eventMessage) {
        RolePO entity = new RolePO();
        entity.setId(event.getId());
        entity.setStatus(RoleStatus.Projection.of(event).getCode());
        entity.setUpdateUserId(EventMessageUtils.resolveOperatorUserId(eventMessage));
        entity.setUpdateTime(event.getEnableTime());
        roleRepository.updateById(entity);
    }

    @EventHandler
    public void on(RoleDisabledEvent event, EventMessage<?> eventMessage) {
        RolePO entity = new RolePO();
        entity.setId(event.getId());
        entity.setStatus(RoleStatus.Projection.of(event).getCode());
        entity.setUpdateUserId(EventMessageUtils.resolveOperatorUserId(eventMessage));
        entity.setUpdateTime(event.getDisableTime());
        roleRepository.updateById(entity);
    }
}
