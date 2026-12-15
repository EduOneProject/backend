package io.github.eduoneproject.eduone.business.common.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.time.Duration;

/**
 * 认证锁定配置
 *
 * @author summerain0
 */
@Data
@Component
@ConfigurationProperties("auth-lock")
public class AuthLockConfig {
    /**
     * 最大失败次数
     */
    private int maxFailCount = 5;

    /**
     * 锁定时间
     */
    private Duration duration = Duration.ofMinutes(15);
}
