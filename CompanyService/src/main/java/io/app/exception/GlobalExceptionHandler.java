package io.app.exception;

import io.app.dto.ApiResponse;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ResourceNotFoundException.class)
    public ApiResponse handleNotFoundException(Exception exception){
        return ApiResponse.builder()
                .status(false)
                .message(exception.getMessage())
                .build();
    }


    @ExceptionHandler(DuplicateFoundException.class)
    public ApiResponse handleDuplicateFoundException(Exception ex){
        return ApiResponse.builder()
                .message(ex.getMessage())
                .status(false)
                .build();
    }

}
