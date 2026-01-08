package com.demo.DoctorUserAdminProject.controller;

import com.demo.DoctorUserAdminProject.dto.request.LogInRequest;
import com.demo.DoctorUserAdminProject.dto.request.UserRequest;
import com.demo.DoctorUserAdminProject.dto.response.APIResponse;
import com.demo.DoctorUserAdminProject.messages.SuccessMessages;
import com.demo.DoctorUserAdminProject.services.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user")
public class UserController {

    private static final Logger log = LoggerFactory.getLogger(UserController.class);
    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public ResponseEntity<APIResponse> login(@RequestBody LogInRequest request) {
        log.info("log in api called");

        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new APIResponse(Boolean.FALSE, userService.logIn(request), SuccessMessages.LOG_IN_SUCCESSFULLY));
    }

    @PostMapping()
    public ResponseEntity<APIResponse> save(@RequestBody UserRequest userRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new APIResponse(Boolean.FALSE, userService.save(userRequest), SuccessMessages.DATA_SAVED_SUCCESSFULLY));
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse> getById(@PathVariable Integer id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new APIResponse(Boolean.FALSE, userService.getById(id), SuccessMessages.DATA_FETCHED_SUCCESSFULLY));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse> deleteById(@PathVariable Integer id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new APIResponse(Boolean.FALSE, userService.deleteById(id), SuccessMessages.DELETED_SUCCESSFULLY));
    }

}
