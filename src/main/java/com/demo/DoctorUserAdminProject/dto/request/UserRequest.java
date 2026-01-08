package com.demo.DoctorUserAdminProject.dto.request;

import lombok.Data;
@Data
public class UserRequest {
    private String name;
    private Integer age;
    private String email;
    private String gender;
    private String phoneNo;
    private String password;

}
