package com.demo.DoctorUserAdminProject.dto.response;

import lombok.Data;

import java.util.List;

@Data
public class DoctorResponse {
    private String name;
    private String designation;
    private Integer rating;
    private Integer age;
    private String email;
    private String gender;
    private String phoneNo;
    private String password;
    private List<AppointmentResponse> appointments;
    private List<LeaveResponse> leaves;
}
