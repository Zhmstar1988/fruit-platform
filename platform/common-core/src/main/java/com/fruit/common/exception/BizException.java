package com.fruit.common.exception;

import com.fruit.common.result.ErrorCode;
import lombok.Getter;

/**
 * 业务异常 - 所有可预期业务异常基类
 */
@Getter
public class BizException extends RuntimeException {
    private final int code;
    private final String businessKey;

    public BizException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
        this.businessKey = null;
    }

    public BizException(ErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.getCode();
        this.businessKey = null;
    }

    public BizException(int code, String message) {
        super(message);
        this.code = code;
        this.businessKey = null;
    }

    public BizException(ErrorCode errorCode, String message, String businessKey) {
        super(message);
        this.code = errorCode.getCode();
        this.businessKey = businessKey;
    }
}
