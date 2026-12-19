package io.github.eduoneproject.eduone.business.kernel.repository.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * 安全对象扩展内容
 *
 * @author summerain0
 */
@Data
public class SecurityObjectExt implements Serializable {
    /**
     * 是否需要授权
     */
    private Boolean authorizationRequired;
}
