package com.study.user.modules.common;

import com.study.user.modules.dto.errors.ErrorField;
import com.study.user.modules.dto.errors.CustomErrorResponse;
import com.study.user.modules.exception.DuplicatedRegisterException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_ENTITY)
    public CustomErrorResponse handlerMethodArgumentNotValidException(MethodArgumentNotValidException exception){
        List<FieldError> fieldErrors = exception.getFieldErrors();
        List<ErrorField> errorFields = fieldErrors.stream()
            .map(fieldError -> new ErrorField(fieldError.getField(), fieldError.getDefaultMessage()))
            .toList();

        return new CustomErrorResponse(
                HttpStatus.UNPROCESSABLE_ENTITY.value(), "Validation error", errorFields
        );
    }

    @ExceptionHandler(DuplicatedRegisterException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public CustomErrorResponse handlerDuplicatedRegisterException(DuplicatedRegisterException exception){
        return CustomErrorResponse.errorConflict(exception.getMessage());
    }

    // Create exception handler to RuntimeException later, status code 500.

}
