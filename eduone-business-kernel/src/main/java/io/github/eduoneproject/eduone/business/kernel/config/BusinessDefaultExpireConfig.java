package io.github.eduoneproject.eduone.business.kernel.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.OffsetDateTime;
import java.time.ZoneId;

/**
 * 业务默认过期时间配置
 *
 * @author summerain0
 */
@Data
@Component
@ConfigurationProperties("business-default-expire")
public class BusinessDefaultExpireConfig {
    /**
     * 默认过期时间：9999-12-31 23:59:59
     */
    private static final OffsetDateTime DEFAULT_EXPIRE_TIME = OffsetDateTime.of(
            LocalDateTime.of(9999, 12, 31, 23, 59, 59),
            ZoneId.systemDefault().getRules().getOffset(LocalDateTime.of(9999, 12, 31, 23, 59, 59))
    );

    /**
     * 账号过期时间
     */
    private OffsetDateTime account = DEFAULT_EXPIRE_TIME;

    /**
     * 账号角色过期时间
     */
    private OffsetDateTime accountRole = DEFAULT_EXPIRE_TIME;

    /**
     * 用户认证过期时间
     */
    private OffsetDateTime userAuth = DEFAULT_EXPIRE_TIME;
}
