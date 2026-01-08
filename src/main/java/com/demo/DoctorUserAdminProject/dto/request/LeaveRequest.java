package com.demo.DoctorUserAdminProject.dto.request;

import lombok.Data;

import java.time.LocalDate;

@Data
public class LeaveRequest {
    private LocalDate fromDate;
    private LocalDate toDate;
    private Integer doctorId;
    private String reason;
}
