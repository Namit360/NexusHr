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

import com.example.HrNexusProject.model.Attendance;
import com.example.HrNexusProject.service.AttendanceService;

@RestController
@RequestMapping("/attendance")
public class AttendanceController {

	@Autowired
	private AttendanceService service;

	@RequestMapping("/load")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public String loadReport() {
		return "Attendance Report .........";
	}

	@GetMapping("/getAllAttendance")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public List<Attendance> getAllAttendance() {
		return service.getAllAttendance();
	}

	@GetMapping("/getAttendance/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public Attendance getAttendanceById(@PathVariable("id") Long id) {
		return service.getAttendanceById(id);
	}

	@PostMapping("/save")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public void saveAttendance(@RequestBody Attendance attend) {
		service.saveAttendance(attend);
	}

	@PutMapping("/update/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public void updateAttendance(@PathVariable Long id, @RequestBody Attendance att) {
		service.updateAttendance(id, att);
	}
	
	@PostMapping("/saveall")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public void saveAttendances(@RequestBody List<Attendance> att) {
		service.saveAttendances(att);
	}
}