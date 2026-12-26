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

import com.example.HrNexusProject.model.Payroll;
import com.example.HrNexusProject.service.PayrollService;

@RestController
@RequestMapping("/payroll")
public class PayrollController {

	@Autowired
	private PayrollService service;

	@RequestMapping("/load")
	@PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
	public String loadReport() {
		return "Payroll Report .........";
	}

	@GetMapping("/getAllPayrolls")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public List<Payroll> getAllPayrolls() {
		return service.getAllPayrolls();
	}

	@GetMapping("/fetchById/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR','EMPLOYEE')")
	public Payroll getPayrollById(@PathVariable("id") Long id) {
		return service.getPayrollById(id);
	}

	@PutMapping("/update/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public void updatePayroll(@PathVariable Long id, @RequestBody Payroll pay) {
		service.updatePayroll(id, pay);
	}

	@PostMapping("/save")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public void savePayroll(@RequestParam Payroll pay) {
		service.savePayroll(pay);
	}

	@PostMapping("/saveall")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public void savePayrolls(@RequestBody List<Payroll> pay) {
		service.savePayrolls(pay);
	}
}
