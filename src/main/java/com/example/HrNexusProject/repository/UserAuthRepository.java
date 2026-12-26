package com.example.HrNexusProject.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.HrNexusProject.model.UserAuth;

@Repository
public interface UserAuthRepository extends JpaRepository<UserAuth, Long>{
	Optional<UserAuth>findByUserEmail(String userEmail);
	Optional<UserAuth>findByResetToken(String token);
}