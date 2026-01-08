package com.demo.DoctorUserAdminProject.exceptions;

import com.demo.DoctorUserAdminProject.dto.response.APIResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalException {

    @ExceptionHandler(DataAlreadyExistsException.class)
    ResponseEntity<APIResponse> exceptionHandler(DataAlreadyExistsException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new APIResponse(Boolean.TRUE, null, e.getMessage()));
    }

    @ExceptionHandler(DataNotFoundException.class)
    ResponseEntity<APIResponse> exceptionHandler(DataNotFoundException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new APIResponse(Boolean.TRUE, null, e.getMessage()));
    }

    @ExceptionHandler(InvalidUserNameOrPasswordException.class)
    ResponseEntity<APIResponse> exceptionHandler(InvalidUserNameOrPasswordException e) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new APIResponse(Boolean.TRUE, null, e.getMessage()));
    }

}
