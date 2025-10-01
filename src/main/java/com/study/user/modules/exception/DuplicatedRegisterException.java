package com.study.user.modules.exception;

public class DuplicatedRegisterException extends RuntimeException{
    public DuplicatedRegisterException(String message){
        super(message);
    }
}
