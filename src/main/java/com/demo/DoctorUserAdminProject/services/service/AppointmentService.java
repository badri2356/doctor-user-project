package com.demo.DoctorUserAdminProject.services.service;

import com.demo.DoctorUserAdminProject.dto.request.AppointmentRequest;
import com.demo.DoctorUserAdminProject.dto.response.AppointmentResponse;

import java.util.List;

public interface AppointmentService {
    AppointmentResponse save(AppointmentRequest appointmentRequest);

    List<AppointmentResponse> getByDoctorId(Integer id);

    List<AppointmentResponse> getByUserId(Integer id);

    AppointmentResponse updateAppointment(Integer id, String status);
}
