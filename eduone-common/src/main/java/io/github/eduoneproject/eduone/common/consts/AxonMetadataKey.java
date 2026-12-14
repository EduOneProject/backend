package io.github.eduoneproject.eduone.common.consts;

/**
 * Axon元数据键
 *
 * @author summerain0
 */
public class AxonMetadataKey {
    /**
     * 服务上下文
     */
    public static final String SERVICE_CONTEXT = "serviceContext";

    /**
     * 跟踪ID，用于串联同一业务过程内连续发出的消息，便于审计
     */
    public static final String TRACE_ID = "traceId";
}
