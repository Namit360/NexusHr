package com.example.HrNexusProject.service;

import java.util.List;

import com.example.HrNexusProject.model.Leave;

public interface LeaveService {
	
	public Leave applyLeave(Leave leave);
	public List<Leave> getAllLeave();
	public Leave getLeaveById(Long id);
	public void updateLeave(Long id, Leave leave);
	public void applyLeaves(List<Leave> leaves);
}