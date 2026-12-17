package io.github.eduoneproject.eduone.query.kernel.repository.useraccount.param;

import io.github.eduoneproject.eduone.query.common.domain.enums.OrderDirection;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.enums.UserAccountSortField;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 用户账号排序条件
 *
 * @author summerain0
 */
@Data
public class UserAccountSortParam implements Serializable {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * 排序字段
     */
    private UserAccountSortField field;

    /**
     * 排序方向
     */
    private OrderDirection direction = OrderDirection.ASC;
}
