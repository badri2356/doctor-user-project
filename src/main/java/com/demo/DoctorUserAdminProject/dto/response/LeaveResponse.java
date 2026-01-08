package com.demo.DoctorUserAdminProject.dto.response;

import lombok.Data;

import java.time.LocalDate;

@Data
public class LeaveResponse {
    private LocalDate fromDate;
    private LocalDate toDate;
    private String status;
    private Integer doctorId;
    private String reason;
}
