package com.parkingsystem.common.exception;

public class InvalidRefreshTokenException extends BusinessException{
    public InvalidRefreshTokenException(ErrorCode errorCode) {
        super(errorCode);
    }
    public  InvalidRefreshTokenException(String message){
        super(ErrorCode.TOKEN_INVALID,message);
    }
    public InvalidRefreshTokenException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }
}
