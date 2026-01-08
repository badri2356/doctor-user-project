package com.demo.DoctorUserAdminProject.entities;

import com.demo.DoctorUserAdminProject.entities.enums.AppointmentStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Appointment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private LocalDate date;
    private LocalTime time;
    @Enumerated(EnumType.STRING)
    private AppointmentStatus status;
    @ManyToOne
    private User user;
    @ManyToOne
    private Doctor doctor;
}
