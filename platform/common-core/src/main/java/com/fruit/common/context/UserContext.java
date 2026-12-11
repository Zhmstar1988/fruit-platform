package com.fruit.common.context;

import com.alibaba.ttl.TransmittableThreadLocal;

/**
 * 当前请求上下文（用户信息透传）
 */
public final class UserContext {
    private static final TransmittableThreadLocal<String> USER_ID = new TransmittableThreadLocal<>();
    private static final TransmittableThreadLocal<String> ROLE = new TransmittableThreadLocal<>();
    private static final TransmittableThreadLocal<String> TRACE_ID = new TransmittableThreadLocal<>();

    private UserContext() {}

    public static void setUserId(String id) { USER_ID.set(id); }
    public static String getUserId() { return USER_ID.get(); }
    public static void setRole(String r) { ROLE.set(r); }
    public static String getRole() { return ROLE.get(); }
    public static void setTraceId(String t) { TRACE_ID.set(t); }
    public static String getTraceId() { return TRACE_ID.get(); }
    public static void clear() {
        USER_ID.remove(); ROLE.remove(); TRACE_ID.remove();
    }
}
