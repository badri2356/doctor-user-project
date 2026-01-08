package com.demo.DoctorUserAdminProject.services.service;

import com.demo.DoctorUserAdminProject.dto.request.LeaveRequest;
import com.demo.DoctorUserAdminProject.dto.response.LeaveResponse;

import java.util.List;

public interface LeaveService {

    LeaveResponse save(LeaveRequest leaveRequest);

    List<LeaveResponse> getByDoctorId(Integer id);

    List<LeaveResponse> getPendingLeaves();

    LeaveResponse updateLeaves(Integer id, String status);


}
