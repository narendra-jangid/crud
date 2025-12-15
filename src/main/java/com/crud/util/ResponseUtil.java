package com.crud.util;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.HashMap;
import java.util.Map;

public final class ResponseUtil {

    private static final Logger logger = LoggerFactory.getLogger(ResponseUtil.class);

    private static final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule());

    private ResponseUtil() {
    }

    /**
     * Build response for Run Time Exceptions
     */
    public static ResponseEntity<String> buildErrorResponse(Exception ex) {

        logger.debug("inside ResponseUtil.buildErrorResponse()");

        Map<String, Object> response = new HashMap<>();
        response.put("success", false);
        response.put("cause", ex.getCause() != null ? ex.getCause().getMessage() : "No cause");
        response.put("errorCode", HttpStatus.INTERNAL_SERVER_ERROR.value());
        response.put("errorMessage", ex.getMessage());

        try {
            String jsonBody = objectMapper.writeValueAsString(response);
            return new ResponseEntity<>(jsonBody, HttpStatus.INTERNAL_SERVER_ERROR);

        } catch (JsonProcessingException e) {
            logger.error("JSON serialization failed in buildErrorResponse", e);
            return new ResponseEntity<>("{\"error\":\"Failed to serialize response\"}", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    /**
     * Success response for Map data
     */
    public static ResponseEntity<String> buildSuccessResponseForMap(
            boolean success,
            Map<String, Object> data,
            short successCode) {

        logger.debug("inside ResponseUtil.buildSuccessResponseForMap()");

        Map<String, Object> response = new HashMap<>();
        response.put("success", success);
        response.put("output", data);
        response.put("successCode", successCode);

        try {
            String jsonBody = objectMapper.writeValueAsString(response);
            return new ResponseEntity<>(jsonBody, HttpStatus.OK);

        } catch (JsonProcessingException e) {
            logger.error("JSON serialization failed in buildSuccessResponseForMap", e);
            return new ResponseEntity<>("{\"error\":\"Failed to serialize response\"}", HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
}
