package com.example.HrNexusProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.HrNexusProject.model.Performance;

@Repository
public interface PerformanceRepository extends JpaRepository<Performance, Long>{

}