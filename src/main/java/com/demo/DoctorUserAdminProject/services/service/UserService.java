package com.demo.DoctorUserAdminProject.services.service;

import com.demo.DoctorUserAdminProject.dto.request.LogInRequest;
import com.demo.DoctorUserAdminProject.dto.request.UserRequest;
import com.demo.DoctorUserAdminProject.dto.response.UserResponse;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

public interface UserService {

    String logIn(LogInRequest logInRequest);

    UserResponse save(UserRequest userRequest);

    UserResponse getById(Integer id);

    List<UserResponse> getAll();

    String deleteById(Integer id);
}
