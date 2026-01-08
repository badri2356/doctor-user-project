package com.demo.DoctorUserAdminProject.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class UserResponse {
    private String name;
    private Integer age;
    private String email;
    private String gender;
    private String phoneNo;
    private List<AppointmentResponse> appointments;
}
