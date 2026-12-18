package com.parkingsystem.common.exception;

public class ResourceNotFoundException extends BusinessException  {
    public ResourceNotFoundException(ErrorCode errorCode) {
        super(errorCode);
    }
}
