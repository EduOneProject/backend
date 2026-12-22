package io.github.eduoneproject.eduone.repository.util;

import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.util.AxonMetaDataUtils;
import org.axonframework.eventhandling.EventMessage;

/**
 * 事件消息工具类
 *
 * @author summerain0
 */
public class EventMessageUtils {
    /**
     * 从事件元数据中解析操作人用户ID
     *
     * @param eventMessage 事件消息
     * @return 操作人用户ID
     */
    public static String resolveOperatorUserId(EventMessage<?> eventMessage) {
        ServiceContext serviceContext = AxonMetaDataUtils.getServiceContext(eventMessage.getMetaData());
        return serviceContext == null ? "-1" : serviceContext.getUserId();
    }
}
