package com.demo.DoctorUserAdminProject.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String designation;
    private Integer rating;
    private Integer age;

    @Column(unique = true)
    private String email;
    private String gender;

    @Column(unique = true)
    private String phoneNo;
    private String password;
    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments = new ArrayList<>();
    @OneToMany(mappedBy = "doctor")
    private List<Leave> leaves = new ArrayList<>();
}
