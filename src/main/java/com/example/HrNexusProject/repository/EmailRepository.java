package com.example.HrNexusProject.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.HrNexusProject.model.EmailLogs;

@Repository
public interface EmailRepository extends JpaRepository<EmailLogs, Long>{

}
