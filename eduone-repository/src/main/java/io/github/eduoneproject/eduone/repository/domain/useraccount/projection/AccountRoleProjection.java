package io.github.eduoneproject.eduone.repository.domain.useraccount.projection;

import io.github.eduoneproject.eduone.domain.api.account.consts.AccountRoleStatus;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountRoleDisabledEvent;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountRoleEnabledEvent;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountRoleGrantedEvent;
import io.github.eduoneproject.eduone.domain.api.account.event.AccountRoleRevokedEvent;
import io.github.eduoneproject.eduone.repository.domain.useraccount.pojo.AccountRolePO;
import io.github.eduoneproject.eduone.repository.domain.useraccount.repository.AccountRoleRepository;
import io.github.eduoneproject.eduone.repository.util.EventMessageUtils;
import lombok.RequiredArgsConstructor;
import org.axonframework.eventhandling.EventHandler;
import org.axonframework.eventhandling.EventMessage;
import org.springframework.stereotype.Component;

/**
 * 账号角色投影
 *
 * @author summerain0
 */
@RequiredArgsConstructor
@Component
public class AccountRoleProjection {
    private final AccountRoleRepository accountRoleRepository;

    @EventHandler
    public void on(AccountRoleGrantedEvent event, EventMessage<?> eventMessage) {
        AccountRolePO entity = new AccountRolePO();
        entity.setId(event.getId());
        entity.setAccountId(event.getAccountId());
        entity.setRoleId(event.getRoleId());
        entity.setGrantBy(EventMessageUtils.resolveOperatorUserId(eventMessage));
        entity.setGrantTime(event.getGrantTime());
        entity.setExpireTime(event.getExpireTime());
        entity.setStatus(AccountRoleStatus.Projection.of(event).getCode());
        entity.setCreateTime(event.getGrantTime());
        entity.setUpdateTime(event.getGrantTime());
        accountRoleRepository.insert(entity);
    }

    @EventHandler
    public void on(AccountRoleRevokedEvent event) {
        accountRoleRepository.deleteById(event.getId());
    }

    @EventHandler
    public void on(AccountRoleEnabledEvent event) {
        AccountRolePO entity = new AccountRolePO();
        entity.setId(event.getId());
        entity.setStatus(AccountRoleStatus.Projection.of(event).getCode());
        entity.setUpdateTime(event.getEnableTime());
        accountRoleRepository.updateById(entity);
    }

    @EventHandler
    public void on(AccountRoleDisabledEvent event) {
        AccountRolePO entity = new AccountRolePO();
        entity.setId(event.getId());
        entity.setStatus(AccountRoleStatus.Projection.of(event).getCode());
        entity.setUpdateTime(event.getDisableTime());
        accountRoleRepository.updateById(entity);
    }
}
