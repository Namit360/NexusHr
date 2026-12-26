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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.HrNexusProject.model.Performance;
import com.example.HrNexusProject.service.PerformanceService;

@RestController
@RequestMapping("/performance")
public class PerformanceController {
	
	@Autowired
	private PerformanceService service;

	@RequestMapping("/load")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public String loadReport() {
		return "Performance Report .........";
	}

	@GetMapping("/getAllPerformance")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public List<Performance> getAllPerformance() {
		return service.getAllPerformance();
	}

	@GetMapping("/fetchById/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public Performance getPerformanceById(@PathVariable Long id) {
		return service.getPerformanceById(id);
	}

	@PutMapping("/update/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public void updatePerformance(@PathVariable Long id, @RequestBody Performance perf) {
		service.updatePerformance(id, perf);
	}

	@PostMapping("/save")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public void savePerformance(@RequestParam Performance perf) {
		service.savePerformance(perf);
	}

	@PostMapping("/saveall")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public void savePerformances(@RequestBody List<Performance> per) {
		service.savePerformances(per);
	}
}
