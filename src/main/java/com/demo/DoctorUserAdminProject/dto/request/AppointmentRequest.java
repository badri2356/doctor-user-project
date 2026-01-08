package com.demo.DoctorUserAdminProject.dto.request;

import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Data
public class AppointmentRequest {
    private LocalDate date;
    private LocalTime time;
    private Integer userId;
    private Integer doctorId;
}
