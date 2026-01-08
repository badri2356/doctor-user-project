package com.demo.DoctorUserAdminProject.controller;

import com.demo.DoctorUserAdminProject.dto.request.AppointmentRequest;
import com.demo.DoctorUserAdminProject.dto.response.APIResponse;
import com.demo.DoctorUserAdminProject.messages.SuccessMessages;
import com.demo.DoctorUserAdminProject.repository.AppointmentRepository;
import com.demo.DoctorUserAdminProject.services.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/appointment")
public class AppointmentController {

    @Autowired
    private AppointmentService appointmentService;

    @PostMapping
    public ResponseEntity<APIResponse> save(@RequestBody AppointmentRequest appointmentRequest) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new APIResponse(Boolean.FALSE, appointmentService.save(appointmentRequest), SuccessMessages.DATA_SAVED_SUCCESSFULLY));
    }

    @GetMapping("/get-by-doctor/{id}")
    public ResponseEntity<APIResponse> getByDoctorId(@PathVariable Integer id) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new APIResponse(Boolean.FALSE, appointmentService.getByDoctorId(id), SuccessMessages.DATA_SAVED_SUCCESSFULLY));
    }

    @GetMapping("/get-by-user/{id}")
    public ResponseEntity<APIResponse> getByUserId(@PathVariable Integer id) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new APIResponse(Boolean.FALSE, appointmentService.getByUserId(id), SuccessMessages.DATA_SAVED_SUCCESSFULLY));
    }

    @PutMapping()
    public ResponseEntity<APIResponse> updateAppointment(@RequestParam Integer id, @RequestParam String status) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(new APIResponse(Boolean.FALSE, appointmentService.updateAppointment(id, status), SuccessMessages.DATA_SAVED_SUCCESSFULLY));
    }

}
