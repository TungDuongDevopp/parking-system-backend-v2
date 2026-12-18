package com.parkingsystem.common.exception;

public class InvalidRequestException extends BusinessException  {
    public InvalidRequestException(ErrorCode errorCode) {
        super(errorCode);
    }
}
