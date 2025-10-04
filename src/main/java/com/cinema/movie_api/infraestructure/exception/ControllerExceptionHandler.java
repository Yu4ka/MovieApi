package com.cinema.movie_api.infraestructure.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ControllerExceptionHandler {

    @ExceptionHandler(DuplicateSessionException.class)
    public ResponseEntity<Map<String, String>> handleDuplicateSession(DuplicateSessionException exception){
        Map<String, String> response = new HashMap<>();
        response.put("Error", exception.getMessage());
        response.put("Message", "Please, insert a valid cinemaRoomId, startTime and endTime");
        return new ResponseEntity<>(response, HttpStatus.CONFLICT);
    }
}
