package com.fruit.common.constant;

public final class FruitHeader {
    public static final String USER_ID = "X-User-Id";
    public static final String USER_ROLE = "X-User-Role";
    public static final String TRACE_ID = "X-Trace-Id";
    public static final String GRAY_TAG = "X-Gray-Tag";
    public static final String IDEMPOTENT_KEY = "X-Idempotent-Key";
    public static final String ORIGIN = "X-Origin";
    public static final String INTERNAL_SECRET = "X-Internal-Secret";
    public static final String SEATA_XID = "tx_xid";

    private FruitHeader() {}
}
