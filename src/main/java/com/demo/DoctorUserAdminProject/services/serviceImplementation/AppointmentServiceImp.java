package com.demo.DoctorUserAdminProject.services.serviceImplementation;

import com.demo.DoctorUserAdminProject.dto.request.AppointmentRequest;
import com.demo.DoctorUserAdminProject.dto.response.AppointmentResponse;
import com.demo.DoctorUserAdminProject.entities.Appointment;
import com.demo.DoctorUserAdminProject.entities.Doctor;
import com.demo.DoctorUserAdminProject.entities.User;
import com.demo.DoctorUserAdminProject.entities.enums.AppointmentStatus;
import com.demo.DoctorUserAdminProject.exceptions.DataAlreadyExistsException;
import com.demo.DoctorUserAdminProject.exceptions.DataNotFoundException;
import com.demo.DoctorUserAdminProject.messages.ErrorMessages;
import com.demo.DoctorUserAdminProject.repository.AppointmentRepository;
import com.demo.DoctorUserAdminProject.repository.DoctorRepository;
import com.demo.DoctorUserAdminProject.repository.UserRepository;
import com.demo.DoctorUserAdminProject.services.service.AppointmentService;
import com.demo.DoctorUserAdminProject.utility.EntityToResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

@Service
public class AppointmentServiceImp implements AppointmentService {
    @Autowired
    private AppointmentRepository appointmentRepository;
    @Autowired
    private DoctorRepository doctorRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public AppointmentResponse save(AppointmentRequest appointmentRequest) {
        Doctor doctor = doctorRepository.findById(appointmentRequest.getDoctorId()).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));
        User user = userRepository.findById(appointmentRequest.getUserId()).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));
        List<Appointment> bookedAppointments = appointmentRepository.bookedAppointment(doctor.getId(), AppointmentStatus.APPROVED.toString());
        List<Appointment> list = bookedAppointments.stream()
                .filter(i -> i.getDate().equals(appointmentRequest.getDate()) && i.getTime().equals(appointmentRequest.getTime())).toList();
        if (!list.isEmpty())
            throw new DataAlreadyExistsException(ErrorMessages.DOCTOR_ALREADY_BOOKED);
        List<Appointment> byUserIdAndDoctorId = appointmentRepository.findByUserIdAndDoctorId(user.getId(), doctor.getId());
        if (!(byUserIdAndDoctorId.isEmpty())) {
            List<Appointment> list1 = byUserIdAndDoctorId.stream()
                    .filter(i -> i.getStatus().equals(AppointmentStatus.BOOKED))
                    .toList();
            if (!list1.isEmpty()) {
                throw new DataAlreadyExistsException(ErrorMessages.ALREADY_ONE_PENDING_APPOINTMENT_IS_REMAIN);
            }
        }
        Appointment appointment = new Appointment();
        appointment.setDate(appointmentRequest.getDate());
        appointment.setTime(appointmentRequest.getTime());
        appointment.setStatus(AppointmentStatus.BOOKED);
        appointment.setUser(user);
        appointment.setDoctor(doctor);
        appointment = appointmentRepository.save(appointment);

        return EntityToResponse.appointmentToResponse(appointment);
    }

    @Override
    public List<AppointmentResponse> getByDoctorId(Integer id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));
        List<Appointment> byDoctorId = appointmentRepository.findByDoctorId(doctor.getId());
        List<AppointmentResponse> appointmentResponses = new ArrayList<>();
        return byDoctorId.stream()
                .map(EntityToResponse::appointmentToResponse)
                .toList();
    }

    @Override
    public List<AppointmentResponse> getByUserId(Integer id) {
        User user = userRepository.findById(id).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));

        List<Appointment> byUserId = appointmentRepository.findByUserId(user.getId());
        List<AppointmentResponse> appointmentResponses = new ArrayList<>();
        return byUserId.stream()
                .map(EntityToResponse::appointmentToResponse)
                .toList();
    }

    @Override
    public AppointmentResponse updateAppointment(Integer id, String status) {
        Appointment appointment = appointmentRepository.findById(id).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));

        AppointmentResponse appointmentResponse = new AppointmentResponse();

        appointment.setStatus(AppointmentStatus.COMPLETED);

        appointmentRepository.save(appointment);

        BeanUtils.copyProperties(appointment, appointmentResponse);

        appointmentResponse.setStatus(AppointmentStatus.COMPLETED.toString());
        appointmentResponse.setUserId(appointment.getUser().getId());
        appointmentResponse.setDoctorId(appointment.getDoctor().getId());
        return appointmentResponse;

    }
}
