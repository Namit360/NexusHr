package com.example.HrNexusProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.HrNexusProject.model.Attendance;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long>{

}