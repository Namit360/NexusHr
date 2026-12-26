package com.example.HrNexusProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HrNexusProject.model.Leave;
import com.example.HrNexusProject.service.LeaveService;

@RestController
@RequestMapping("/leave")
public class LeaveController {

	@Autowired
	private LeaveService service;

	@RequestMapping("/load")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public String loadReport() {
		return "Leave report .........";
	}

	@GetMapping("/getAllLeaves")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public List<Leave> getAllLeaves() {
		return service.getAllLeave();
	}

	@GetMapping("/fetchById/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public Leave getLeaveById(@PathVariable("id") Long id) {
		return service.getLeaveById(id);
	}

	@PutMapping("/update/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public void updateLeave(@PathVariable Long id, @RequestBody Leave leave) {
		service.updateLeave(id, leave);
	}

	@PostMapping("/save")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public void applyLeave(@RequestBody Leave leave) {
		service.applyLeave(leave);
	}

	@PostMapping("/saveall")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public void applyLeaves(@RequestBody List<Leave> leaves) {
		service.applyLeaves(leaves);
	}
}
