package com.demo.DoctorUserAdminProject.services.serviceImplementation;

import com.demo.DoctorUserAdminProject.dto.request.LeaveRequest;
import com.demo.DoctorUserAdminProject.dto.response.LeaveResponse;
import com.demo.DoctorUserAdminProject.entities.Doctor;
import com.demo.DoctorUserAdminProject.entities.Leave;
import com.demo.DoctorUserAdminProject.entities.enums.LeaveStatus;
import com.demo.DoctorUserAdminProject.exceptions.DataNotFoundException;
import com.demo.DoctorUserAdminProject.messages.ErrorMessages;
import com.demo.DoctorUserAdminProject.repository.DoctorRepository;
import com.demo.DoctorUserAdminProject.repository.LeaveRepository;
import com.demo.DoctorUserAdminProject.services.service.LeaveService;
import com.demo.DoctorUserAdminProject.utility.EntityToResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class LeaveServiceImp implements LeaveService {
    @Autowired
    private LeaveRepository leaveRepository;
    @Autowired
    private DoctorRepository doctorRepository;

    @Override
    public LeaveResponse save(LeaveRequest leaveRequest) {
        Doctor doctor = doctorRepository.findById(leaveRequest.getDoctorId()).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));
        Leave leave = new Leave();
        BeanUtils.copyProperties(leaveRequest, leave);
        leave.setStatus(LeaveStatus.PENDING);
        leave.setDoctor(doctor);
        leave = leaveRepository.save(leave);
        return EntityToResponse.leaveToResponse(leave);
    }

    @Override
    public List<LeaveResponse> getByDoctorId(Integer id) {
        Doctor doctor = doctorRepository.findById(id).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));
        List<Leave> leaves = doctor.getLeaves();
        List<LeaveResponse> leaveResponses = new ArrayList<>();
//        for (Leave leave : leaves) {
//            LeaveResponse leaveResponse = new LeaveResponse();
//            LeaveResponse leaveResponse1 = EntityToResponse.leaveToResponse(leave);
//            leaveResponses.add(leaveResponse1);
//        }
        return leaves.stream().map(EntityToResponse::leaveToResponse).collect(Collectors.toList());

    }

    @Override
    public List<LeaveResponse> getPendingLeaves() {
        List<Leave> byStatus = leaveRepository.findByStatus();
        List<LeaveResponse> leaveResponses = new ArrayList<>();
        return byStatus.stream().map(EntityToResponse::leaveToResponse).collect(Collectors.toList());
    }

    @Override
    public LeaveResponse updateLeaves(Integer id, String status) {
        Leave leave = leaveRepository.findById(id).orElseThrow(() -> new DataNotFoundException(ErrorMessages.DATA_NOT_FOUND));
        leave.setStatus(status.equalsIgnoreCase(LeaveStatus.REJECTED.toString()) ? LeaveStatus.REJECTED : LeaveStatus.APPROVED);

        leave = leaveRepository.save(leave);
        return EntityToResponse.leaveToResponse(leave);
    }
}
