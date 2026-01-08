package com.demo.DoctorUserAdminProject.services.serviceImplementation;

import com.demo.DoctorUserAdminProject.dto.request.LogInRequest;
import com.demo.DoctorUserAdminProject.dto.request.UserRequest;
import com.demo.DoctorUserAdminProject.dto.response.UserResponse;
import com.demo.DoctorUserAdminProject.entities.User;
import com.demo.DoctorUserAdminProject.exceptions.DataAlreadyExistsException;
import com.demo.DoctorUserAdminProject.exceptions.DataNotFoundException;
import com.demo.DoctorUserAdminProject.exceptions.InvalidUserNameOrPasswordException;
import com.demo.DoctorUserAdminProject.messages.ErrorMessages;
import com.demo.DoctorUserAdminProject.repository.UserRepository;
import com.demo.DoctorUserAdminProject.security.JwtService;
import com.demo.DoctorUserAdminProject.services.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImp implements UserService {

    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private JwtService jwtService;

    @Override
    public String logIn(LogInRequest logInRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        logInRequest.getUserEmail(),
                        logInRequest.getPassword()
                )
        );

        if (!authentication.isAuthenticated()) {
            throw new InvalidUserNameOrPasswordException(ErrorMessages.INVALID_USERNAME_PASSWORD);
        }
        return jwtService.getToken(logInRequest.getUserEmail());
    }

    @Override
    public UserResponse save(UserRequest userRequest) {
        userRepository.findByEmail(userRequest.getEmail()).ifPresent(i -> {
            throw new DataAlreadyExistsException(ErrorMessages.DATA_ALREADY_EXISTS);
        });
        User user = new User();
        BeanUtils.copyProperties(userRequest, user);
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        User save = userRepository.save(user);
        UserResponse response = new UserResponse();
        BeanUtils.copyProperties(save, response);
        return response;
    }

    @Override
    public UserResponse getById(Integer id) {

        User user = userRepository.findById(id).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));
        UserResponse userResponse = new UserResponse();
        BeanUtils.copyProperties(user, userResponse);

        return userResponse;
    }

    @Override
    public List<UserResponse> getAll() {
        List<User> all = userRepository.findAll();
        List<UserResponse> responses = new ArrayList<>();

        for (User user : all) {
            UserResponse response = new UserResponse();
            BeanUtils.copyProperties(user, response);
            responses.add(response);
        }
        return responses;
    }

    @Override
    public String deleteById(Integer id) {
        User user = userRepository.findById(id).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));

        userRepository.deleteById(id);

        return "Deleted Successfully";
    }


}
