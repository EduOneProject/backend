package io.github.eduoneproject.eduone.common.domain.context;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Set;

/**
 * Graphql请求标识信息
 *
 * @author summerain0
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GraphqlRequestIdentity implements Serializable {
    /**
     * 请求方法集合
     * <p>示例：MUTATION.applyImageCaptcha</p>
     */
    private Set<String> methods;
}
