package com.parkingsystem.common.exception;

public class ConflictException extends BusinessException {
    public ConflictException(ErrorCode errorCode) {
        super(errorCode);
    }

    public ConflictException(String message) {
        super(ErrorCode.BUSINESS_CONFLICT, message);
    }

    public ConflictException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }
}
