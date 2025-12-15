package com.crud.handller;

import com.crud.util.ResponseUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {


    @ExceptionHandler(value = Exception.class)
    public ResponseEntity<String> handleException(Exception e, HttpServletRequest request) {
        log.info("Exception caught in GlobalExceptionHandler.........");
        return ResponseUtil.buildErrorResponse(e);
    }

}

