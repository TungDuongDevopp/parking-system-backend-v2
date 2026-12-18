package com.parkingsystem.common.exception;

public class ResourceDuplicateException extends BusinessException  {
    public ResourceDuplicateException(ErrorCode errorCode) {
        super(errorCode);
    }
}
