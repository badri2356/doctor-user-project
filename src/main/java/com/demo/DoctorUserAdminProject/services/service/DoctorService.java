package com.demo.DoctorUserAdminProject.services.service;

import com.demo.DoctorUserAdminProject.dto.request.DoctorRequest;
import com.demo.DoctorUserAdminProject.dto.response.DoctorResponse;

import java.util.List;

public interface DoctorService {
    DoctorResponse save(DoctorRequest doctorRequest);

    DoctorResponse getById(Integer id);

    List<DoctorResponse> getAll();

    String deleteById(Integer id);
}
