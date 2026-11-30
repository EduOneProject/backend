package io.github.eduoneproject.eduone.query.kernel.repository.user.param;

import io.github.eduoneproject.eduone.query.common.domain.enums.OrderDirection;
import io.github.eduoneproject.eduone.query.kernel.repository.user.enums.UserSortField;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户排序条件
 *
 * @author summerain0
 */
@Data
public class UserSortParam implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 排序字段
     */
    private UserSortField field;

    /**
     * 排序方向
     */
    private OrderDirection direction = OrderDirection.ASC;
}
