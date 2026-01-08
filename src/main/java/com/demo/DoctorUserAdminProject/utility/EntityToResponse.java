package com.demo.DoctorUserAdminProject.utility;

import com.demo.DoctorUserAdminProject.dto.request.LeaveRequest;
import com.demo.DoctorUserAdminProject.dto.response.AppointmentResponse;
import com.demo.DoctorUserAdminProject.dto.response.LeaveResponse;
import com.demo.DoctorUserAdminProject.dto.response.UserResponse;
import com.demo.DoctorUserAdminProject.entities.Appointment;
import com.demo.DoctorUserAdminProject.entities.Leave;
import com.demo.DoctorUserAdminProject.entities.User;
import org.springframework.http.ResponseEntity;

public class EntityToResponse {

    public static LeaveResponse leaveToResponse(Leave leave) {
        LeaveResponse leaveResponse = new LeaveResponse();
        leaveResponse.setStatus(leave.getStatus().toString());
        leaveResponse.setDoctorId(leave.getDoctor().getId());
        leaveResponse.setReason(leave.getReason());
        leaveResponse.setToDate(leave.getToDate());
        leaveResponse.setFromDate(leave.getFromDate());

        return leaveResponse;
    }

    public static AppointmentResponse appointmentToResponse(Appointment appointment) {
        AppointmentResponse appointmentResponse = new AppointmentResponse();

        appointmentResponse.setDate(appointment.getDate());
        appointmentResponse.setId(appointment.getId());
        appointmentResponse.setTime(appointment.getTime());
        appointmentResponse.setStatus(appointment.getStatus().toString());
        appointmentResponse.setUserId(appointment.getUser().getId());
        appointmentResponse.setDoctorId(appointment.getDoctor().getId());

        return appointmentResponse;
    }


}
