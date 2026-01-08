package com.demo.DoctorUserAdminProject.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
    @Id
    @Column(name = "userId")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private Integer age;

    @Column(unique = true)
    private String email;
    private String gender;

    @Column(unique = true)
    private String phoneNo;
    private String password;

    @OneToMany(mappedBy = "user")
    private List<Appointment> appointments = new ArrayList<>();


}
