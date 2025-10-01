package com.study.user.modules.dto.errors;

import org.springframework.http.HttpStatus;

import java.util.List;

public record CustomErrorResponse(int status, String message, List<ErrorField> errors){
    public static CustomErrorResponse defaultError(String message){
        return new CustomErrorResponse(HttpStatus.BAD_REQUEST.value(), message, List.of());
    }

    public static CustomErrorResponse errorConflict(String message){
        return new CustomErrorResponse(HttpStatus.CONFLICT.value(), message, List.of());
    }

}
