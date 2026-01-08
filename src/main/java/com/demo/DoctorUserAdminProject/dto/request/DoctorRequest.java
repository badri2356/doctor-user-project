package com.demo.DoctorUserAdminProject.dto.request;

import lombok.Data;

@Data
public class DoctorRequest {
    private String name;
    private String designation;
    private Integer rating;
    private Integer age;
    private String email;
    private String gender;
    private String phoneNo;
    private String password;

}
