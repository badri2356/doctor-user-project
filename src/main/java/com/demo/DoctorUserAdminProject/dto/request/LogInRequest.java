package com.demo.DoctorUserAdminProject.dto.request;

import lombok.Data;

@Data
public class LogInRequest {
    private String userEmail;
    private String password;
}
