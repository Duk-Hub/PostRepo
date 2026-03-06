package com.bootcamp.post.global.exception;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public String handleCustomException(CustomException ex, HttpServletResponse response) {
        response.setStatus(ex.getErrorCode().getStatus().value());
        return "error/404";
    }
}
