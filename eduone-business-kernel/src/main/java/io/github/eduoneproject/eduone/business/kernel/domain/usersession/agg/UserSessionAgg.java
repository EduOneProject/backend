package io.github.eduoneproject.eduone.business.kernel.domain.usersession.agg;

import io.github.eduoneproject.eduone.business.kernel.domain.usersession.command.CreateUserSessionCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.usersession.command.RevokeUserSessionCommand;
import io.github.eduoneproject.eduone.business.kernel.domain.usersession.command.RotateUserSessionTokenCommand;
import io.github.eduoneproject.eduone.domain.api.usersession.consts.UserSessionStatus;
import io.github.eduoneproject.eduone.domain.api.usersession.event.UserSessionCreatedEvent;
import io.github.eduoneproject.eduone.domain.api.usersession.event.UserSessionRevokedEvent;
import io.github.eduoneproject.eduone.domain.api.usersession.event.UserSessionTokenRotatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.axonframework.commandhandling.CommandHandler;
import org.axonframework.eventsourcing.EventSourcingHandler;
import org.axonframework.modelling.command.AggregateIdentifier;
import org.axonframework.modelling.command.AggregateLifecycle;
import org.axonframework.spring.stereotype.Aggregate;

import java.time.OffsetDateTime;

/**
 * 用户会话聚合根
 *
 * @author summerain0
 */
@Slf4j
@Aggregate
public class UserSessionAgg {
    /**
     * 会话ID
     */
    @AggregateIdentifier
    private String id;

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 会话状态
     */
    private UserSessionStatus status;

    /**
     * 激活时间
     */
    private OffsetDateTime activeTime;

    /**
     * 过期时间
     */
    private OffsetDateTime expireTime;

    /**
     * 终止时间
     */
    private OffsetDateTime terminateTime;

    public UserSessionAgg() {
    }

    @CommandHandler
    public UserSessionAgg(CreateUserSessionCommand command) {
        UserSessionCreatedEvent event = new UserSessionCreatedEvent();
        event.setId(command.getId());
        event.setUserId(command.getUserId());
        event.setActiveTime(command.getActiveTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(RotateUserSessionTokenCommand command) {
        UserSessionTokenRotatedEvent event = new UserSessionTokenRotatedEvent();
        event.setId(command.getId());
        event.setUserId(this.userId);
        event.setRotateTime(command.getRotateTime());
        AggregateLifecycle.apply(event);
    }

    @CommandHandler
    public void handle(RevokeUserSessionCommand command) {
        UserSessionRevokedEvent event = new UserSessionRevokedEvent();
        event.setId(command.getId());
        event.setRevokeTime(command.getRevokeTime());
        AggregateLifecycle.apply(event);
    }

    @EventSourcingHandler
    public void on(UserSessionCreatedEvent event) {
        this.id = event.getId();
        this.userId = event.getUserId();
        this.activeTime = event.getActiveTime();
    }

    @EventSourcingHandler
    public void on(UserSessionTokenRotatedEvent event) {
        this.id = event.getId();
        this.userId = event.getUserId();
    }

    @EventSourcingHandler
    public void on(UserSessionRevokedEvent event) {
        this.id = event.getId();
        this.status = UserSessionStatus.Projection.of(event);
        this.terminateTime = event.getRevokeTime();
    }
}
