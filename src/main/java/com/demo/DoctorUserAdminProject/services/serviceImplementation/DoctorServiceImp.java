package com.demo.DoctorUserAdminProject.services.serviceImplementation;

import com.demo.DoctorUserAdminProject.dto.request.DoctorRequest;
import com.demo.DoctorUserAdminProject.dto.response.DoctorResponse;
import com.demo.DoctorUserAdminProject.entities.Doctor;
import com.demo.DoctorUserAdminProject.exceptions.DataAlreadyExistsException;
import com.demo.DoctorUserAdminProject.exceptions.DataNotFoundException;
import com.demo.DoctorUserAdminProject.messages.ErrorMessages;
import com.demo.DoctorUserAdminProject.repository.DoctorRepository;
import com.demo.DoctorUserAdminProject.services.service.DoctorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class DoctorServiceImp implements DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public DoctorResponse save(DoctorRequest doctorRequest) {
        doctorRepository.findByEmail(doctorRequest.getEmail()).ifPresent(i -> {
            throw new DataAlreadyExistsException(ErrorMessages.DATA_ALREADY_EXISTS);
        });
        Doctor doctor = new Doctor();
        BeanUtils.copyProperties(doctorRequest, doctor);
        doctor = doctorRepository.save(doctor);
        DoctorResponse doctorResponse = new DoctorResponse();
        BeanUtils.copyProperties(doctor, doctorResponse);

        return doctorResponse;
    }

    @Override
    public DoctorResponse getById(Integer id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));
        DoctorResponse doctorResponse = new DoctorResponse();
        BeanUtils.copyProperties(doctor, doctorResponse);
        return doctorResponse;
    }

    @Override
    public List<DoctorResponse> getAll() {
        List<Doctor> all = doctorRepository.findAll();

        List<DoctorResponse> responses = new ArrayList<>();
        for (Doctor doctor : all) {
            DoctorResponse response = new DoctorResponse();
            BeanUtils.copyProperties(doctor, response);
            responses.add(response);
        }
        return responses;
    }

    @Override
    public String deleteById(Integer id) {
        doctorRepository.deleteById(id);
        return "Deleted Successfully";
    }
}