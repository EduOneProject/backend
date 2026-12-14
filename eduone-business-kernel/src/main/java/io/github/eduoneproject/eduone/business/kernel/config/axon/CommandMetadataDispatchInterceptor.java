package io.github.eduoneproject.eduone.business.kernel.config.axon;

import io.github.eduoneproject.eduone.common.consts.AxonMetadataKey;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContextLocal;
import io.github.eduoneproject.eduone.common.domain.context.TraceContextLocal;
import org.apache.commons.lang3.StringUtils;
import org.axonframework.commandhandling.CommandMessage;
import org.axonframework.messaging.MessageDispatchInterceptor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiFunction;

/**
 * 命令元数据拦截器
 *
 * @author summerain0
 */
@Component
public class CommandMetadataDispatchInterceptor implements MessageDispatchInterceptor<CommandMessage<?>> {
    @NonNull
    @Override
    public BiFunction<Integer, CommandMessage<?>, CommandMessage<?>> handle(
            @NonNull List<? extends CommandMessage<?>> messages
    ) {
        return (index, message) -> {
            Map<String, Object> metaData = new HashMap<>();
            // 服务上下文
            ServiceContext serviceContext = ServiceContextLocal.getServiceContext();
            if (serviceContext != null) {
                metaData.put(AxonMetadataKey.SERVICE_CONTEXT, serviceContext.toJson());
            }
            // 跟踪ID
            Object traceIdValue = message.getMetaData().get(AxonMetadataKey.TRACE_ID);
            String traceId = traceIdValue == null ? null : traceIdValue.toString();
            if (StringUtils.isBlank(traceId)) {
                traceId = TraceContextLocal.getOrCreateTraceId();
            }
            metaData.put(AxonMetadataKey.TRACE_ID, traceId);
            return message.andMetaData(metaData);
        };
    }
}
