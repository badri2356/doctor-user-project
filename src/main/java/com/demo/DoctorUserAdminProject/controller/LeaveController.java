package com.demo.DoctorUserAdminProject.controller;

import com.demo.DoctorUserAdminProject.dto.request.LeaveRequest;
import com.demo.DoctorUserAdminProject.dto.response.APIResponse;
import com.demo.DoctorUserAdminProject.messages.SuccessMessages;
import com.demo.DoctorUserAdminProject.services.service.LeaveService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/leave")
public class LeaveController {
    @Autowired
    private LeaveService leaveService;

    @PostMapping
    public ResponseEntity<APIResponse> save(@RequestBody LeaveRequest leaveRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new APIResponse(Boolean.FALSE, leaveService.save(leaveRequest), SuccessMessages.DATA_SAVED_SUCCESSFULLY));
    }

    @GetMapping("{id}")
    public ResponseEntity<APIResponse> getByDoctorId(@PathVariable Integer id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new APIResponse(Boolean.FALSE, leaveService.getByDoctorId(id), SuccessMessages.DATA_FETCHED_SUCCESSFULLY));
    }

    @GetMapping
    public ResponseEntity<APIResponse> getPendingLeaves() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new APIResponse(Boolean.FALSE, leaveService.getPendingLeaves(), SuccessMessages.DATA_FETCHED_SUCCESSFULLY));
    }

    @PutMapping()
    public ResponseEntity<APIResponse> updateLeaves(@RequestParam Integer id, @RequestParam String status) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(new APIResponse(Boolean.FALSE, leaveService.updateLeaves(id, status), SuccessMessages.DATA_UPDATED_SUCCESSFULLY));
    }


}
