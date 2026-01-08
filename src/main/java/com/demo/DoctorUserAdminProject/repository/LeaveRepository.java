package com.demo.DoctorUserAdminProject.repository;

import com.demo.DoctorUserAdminProject.entities.Leave;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LeaveRepository extends JpaRepository<Leave, Integer> {

    @Query(value = " select * from leave where status='PENDING'", nativeQuery = true)
    List<Leave> findByStatus();

}
