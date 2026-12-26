package com.example.HrNexusProject.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HrNexusProject.model.Employee;
import com.example.HrNexusProject.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

	@Autowired
	private EmployeeService service;

	@RequestMapping("/load")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public String loadReport() {
		return "Employee Report .........";
	}

	@GetMapping("/get")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public List<Employee> getProducts() {
		return service.getAllEmployee();
	}

	@GetMapping("/fetchById/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER','EMPLOYEE')")
	public Employee getEmployeeById(@PathVariable("id") Long id) {
		return service.getEmployeeById(id);
	}

	@DeleteMapping("/delete/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public String deleteProduct(@PathVariable("id") Long id) {
		return service.deleteEmployeeById(id);
	}

	@PostMapping("/add")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public void addProduct(@RequestBody Employee emp) {
		service.saveEmployee(emp);
	}

	@PutMapping("/update/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public void updateProduct(@PathVariable Long id, @RequestBody Employee emp) {
		service.updateEmployee(id, emp);
	}
	
	@PostMapping("/saveall")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public void saveEmployees(@RequestBody List<Employee> emp) {
		service.saveEmployees(emp);
	}
}
