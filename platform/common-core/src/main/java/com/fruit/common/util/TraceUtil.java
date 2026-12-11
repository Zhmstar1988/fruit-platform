package com.fruit.common.util;

import com.fruit.common.context.UserContext;
import io.opentelemetry.api.trace.Span;
import org.slf4j.MDC;

import java.util.UUID;

public final class TraceUtil {
    public static String generateTraceId() {
        return UUID.randomUUID().toString().replace("-", "");
    }

    public static void setTrace(String traceId) {
        UserContext.setTraceId(traceId);
        MDC.put("traceId", traceId);
    }

    public static String getTrace() {
        String t = UserContext.getTraceId();
        if (t == null) t = MDC.get("traceId");
        if (t == null) t = Span.current().getSpanContext().getTraceId();
        return t;
    }

    public static void clear() {
        UserContext.clear();
        MDC.remove("traceId");
    }
    private TraceUtil() {}
}
