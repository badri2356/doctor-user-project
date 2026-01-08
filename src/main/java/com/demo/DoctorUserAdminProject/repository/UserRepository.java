package com.demo.DoctorUserAdminProject.repository;

import com.demo.DoctorUserAdminProject.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Integer> {

    Optional<User> findByEmail(String email);
}
