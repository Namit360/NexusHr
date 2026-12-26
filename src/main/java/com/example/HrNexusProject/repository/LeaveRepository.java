package com.example.HrNexusProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.HrNexusProject.model.Leave;

@Repository
public interface LeaveRepository extends JpaRepository<Leave, Long> {

}
