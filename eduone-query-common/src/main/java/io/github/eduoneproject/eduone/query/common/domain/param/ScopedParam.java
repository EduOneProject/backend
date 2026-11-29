package io.github.eduoneproject.eduone.query.common.domain.param;

import io.github.eduoneproject.eduone.common.domain.scope.ResourceScope;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 带数据权限范围的查询参数基类
 * <p>范围由注入器统一填充，禁止由接口调用方传入。</p>
 *
 * @author summerain0
 */
@Data
public abstract class ScopedParam implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 可见数据范围
     */
    private ResourceScope scope;
}
