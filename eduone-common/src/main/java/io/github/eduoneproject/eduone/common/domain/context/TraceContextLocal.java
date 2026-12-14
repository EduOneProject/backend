package io.github.eduoneproject.eduone.common.domain.context;

import io.github.eduoneproject.eduone.common.util.IdUtils;
import org.apache.commons.lang3.StringUtils;

/**
 * 当前线程跟踪ID上下文
 *
 * @author summerain0
 */
public class TraceContextLocal {
    private static final ThreadLocal<String> TRACE_ID_THREAD_LOCAL = new ThreadLocal<>();

    private TraceContextLocal() {
    }

    /**
     * 设置当前线程的跟踪ID
     *
     * @param traceId 跟踪ID
     */
    public static void setTraceId(String traceId) {
        TRACE_ID_THREAD_LOCAL.set(traceId);
    }

    /**
     * 获取当前线程的跟踪ID
     *
     * @return 跟踪ID，当前线程未绑定时返回null
     */
    public static String getTraceId() {
        return TRACE_ID_THREAD_LOCAL.get();
    }

    /**
     * 获取当前线程的跟踪ID，不存在时生成并绑定到当前线程
     *
     * @return 跟踪ID
     */
    public static String getOrCreateTraceId() {
        String traceId = TRACE_ID_THREAD_LOCAL.get();
        if (StringUtils.isBlank(traceId)) {
            traceId = IdUtils.uuid();
            TRACE_ID_THREAD_LOCAL.set(traceId);
        }
        return traceId;
    }

    /**
     * 移除当前线程的跟踪ID
     */
    public static void clear() {
        TRACE_ID_THREAD_LOCAL.remove();
    }
}
