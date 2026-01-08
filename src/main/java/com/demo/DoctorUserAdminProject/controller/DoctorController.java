package com.demo.DoctorUserAdminProject.controller;

import com.demo.DoctorUserAdminProject.dto.request.DoctorRequest;
import com.demo.DoctorUserAdminProject.dto.response.APIResponse;
import com.demo.DoctorUserAdminProject.messages.SuccessMessages;
import com.demo.DoctorUserAdminProject.services.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/doctor")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @PostMapping()
    public ResponseEntity<APIResponse> save(@RequestBody DoctorRequest doctorRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new APIResponse(Boolean.FALSE, doctorService.save(doctorRequest), SuccessMessages.DATA_SAVED_SUCCESSFULLY));
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponse> getById(@PathVariable Integer id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new APIResponse(Boolean.FALSE, doctorService.getById(id), SuccessMessages.DATA_FETCHED_SUCCESSFULLY));
    }

    @GetMapping()
    public ResponseEntity<APIResponse> getAll() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new APIResponse(Boolean.FALSE, doctorService.getAll(), SuccessMessages.DATA_FETCHED_SUCCESSFULLY));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse> deleteById(@PathVariable Integer id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new APIResponse(Boolean.FALSE, doctorService.deleteById(id), SuccessMessages.DELETED_SUCCESSFULLY));
    }

}
