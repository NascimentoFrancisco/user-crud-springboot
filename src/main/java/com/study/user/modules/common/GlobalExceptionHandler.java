package com.study.user.modules.common;

import com.study.user.modules.dto.errors.ErrorField;
import com.study.user.modules.dto.errors.CustomErrorResponse;
import com.study.user.modules.exception.DuplicatedRegisterException;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import io.jsonwebtoken.security.SignatureException;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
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

    @ExceptionHandler(BadCredentialsException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public CustomErrorResponse handlerBadCredentialsException(BadCredentialsException exception){
        return new CustomErrorResponse(
                HttpStatus.UNAUTHORIZED.value(),
                "Invalid credentials.",
                List.of()
        );
    }

    @ExceptionHandler(AuthenticationException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public CustomErrorResponse handlerAuthenticationException(AuthenticationException exception){
        return new CustomErrorResponse(
            HttpStatus.FORBIDDEN.value(),
            "Access denied, you do not have permission for this operation.",
            List.of()
        );
    }

//    @ExceptionHandler({
//            ExpiredJwtException.class,
//            MalformedJwtException.class,
//            SignatureException.class,
//            UnsupportedJwtException.class
//    })
//    @ResponseStatus(HttpStatus.UNAUTHORIZED)
//    public CustomErrorResponse handlerJwtException(Exception exception){
//
//        String message = "Invalid token";
//
//        if (exception instanceof ExpiredJwtException) {
//            message = "Token expired";
//        } else if (exception instanceof MalformedJwtException) {
//            message = "Invalid token format";
//        } else if (exception instanceof SignatureException) {
//            message = "Invalid token signature";
//        } else if (exception instanceof UnsupportedJwtException) {
//            message = "Unsupported token";
//        }
//
//        return new CustomErrorResponse(
//                HttpStatus.UNAUTHORIZED.value(), message, List.of()
//        );
//    }

    // Create exception handler to RuntimeException later, status code 500.

}
