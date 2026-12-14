package io.github.eduoneproject.eduone.business.kernel.config.axon;

import io.github.eduoneproject.eduone.common.consts.AxonMetadataKey;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContext;
import io.github.eduoneproject.eduone.common.domain.context.ServiceContextLocal;
import org.axonframework.commandhandling.CommandMessage;
import org.axonframework.messaging.MessageDispatchInterceptor;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Component;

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
            ServiceContext serviceContext = ServiceContextLocal.getServiceContext();
            if (serviceContext != null) {
                return message.andMetaData(Map.of(AxonMetadataKey.SERVICE_CONTEXT, serviceContext.toJson()));
            }
            return message;
        };
    }
}
