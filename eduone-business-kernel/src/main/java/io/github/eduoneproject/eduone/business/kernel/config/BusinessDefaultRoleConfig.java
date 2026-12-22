package io.github.eduoneproject.eduone.business.kernel.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

/**
 * 业务默认角色配置
 *
 * @author summerain0
 */
@Data
@Component
@ConfigurationProperties("business-default-role")
public class BusinessDefaultRoleConfig {
    /**
     * 学员角色ID
     */
    private String student;
}
