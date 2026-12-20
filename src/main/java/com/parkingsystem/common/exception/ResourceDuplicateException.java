package com.parkingsystem.common.exception;

public class ResourceDuplicateException extends BusinessException {
    public ResourceDuplicateException(ErrorCode errorCode) {
        super(errorCode);
    }

    public ResourceDuplicateException(String message) {
        super(ErrorCode.DUPLICATE_RESOURCE, message);
    }

    public ResourceDuplicateException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }
}
