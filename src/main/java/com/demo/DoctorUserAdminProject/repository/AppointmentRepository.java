package com.demo.DoctorUserAdminProject.repository;

import com.demo.DoctorUserAdminProject.entities.Appointment;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface AppointmentRepository extends JpaRepository<Appointment, Integer> {
    @Query("SELECT a FROM Appointment a WHERE a.doctor.id = :id AND LOWER(a.status) = LOWER(:status)")
    List<Appointment> bookedAppointment(@Param("id") Integer id, @Param("status") String status);

    List<Appointment> findByDoctorId(Integer id);

    List<Appointment> findByUserId(Integer id);

    List<Appointment> findByUserIdAndDoctorId(Integer userId, Integer doctorId);

}
