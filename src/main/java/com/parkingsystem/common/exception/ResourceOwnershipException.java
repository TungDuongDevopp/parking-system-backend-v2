package com.parkingsystem.common.exception;

public class ResourceOwnershipException extends BusinessException {
    public ResourceOwnershipException(String message) {
        super(ErrorCode.INVALID_REQUEST, message);
    }
    public ResourceOwnershipException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }
    public ResourceOwnershipException(ErrorCode errorCode) {
        super(errorCode);
    }
}
