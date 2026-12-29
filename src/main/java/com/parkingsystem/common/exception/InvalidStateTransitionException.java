package com.parkingsystem.common.exception;

public class InvalidStateTransitionException extends BusinessException {
    public InvalidStateTransitionException(ErrorCode errorCode) {
        super(errorCode);
    }

    public InvalidStateTransitionException(String message) {
        super(ErrorCode.STATE_INVALID, message);
    }

    public InvalidStateTransitionException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }
}
