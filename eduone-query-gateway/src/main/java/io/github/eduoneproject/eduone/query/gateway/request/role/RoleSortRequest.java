package io.github.eduoneproject.eduone.query.gateway.request.role;

import io.github.eduoneproject.eduone.query.common.domain.enums.OrderDirection;
import io.github.eduoneproject.eduone.query.kernel.repository.role.enums.RoleSortField;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 角色排序条件请求体
 *
 * @author summerain0
 */
@Data
public class RoleSortRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 排序字段
     */
    private RoleSortField field;

    /**
     * 排序方向
     */
    private OrderDirection direction = OrderDirection.ASC;
}
