package io.github.eduoneproject.eduone.query.gateway.request.useraccount;

import io.github.eduoneproject.eduone.query.common.domain.enums.OrderDirection;
import io.github.eduoneproject.eduone.query.kernel.repository.useraccount.enums.UserAccountSortField;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户账号信息排序条件
 *
 * @author summerain0
 */
@Data
public class UserAccountSortRequest implements Serializable {
    /**
     * 排序字段
     */
    private UserAccountSortField field;

    /**
     * 排序方向
     */
    private OrderDirection direction = OrderDirection.ASC;
}
