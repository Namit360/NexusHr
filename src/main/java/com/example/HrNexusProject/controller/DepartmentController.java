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

import com.example.HrNexusProject.model.Department;
import com.example.HrNexusProject.repository.DepartmentRepository;
import com.example.HrNexusProject.service.DepartmentService;

@RestController
@RequestMapping("/dept")
public class DepartmentController {
	
	@Autowired
	private DepartmentService service;

	@Autowired
	private DepartmentRepository repo;

	@RequestMapping("/load")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public String loadReport() {
		return "Department Report .........";
	}

	@GetMapping("/getAllDepartment")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public List<Department> getAllDepartment() {
		return service.getAllDepartment();
	}

	@GetMapping("/fetchById/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public Department getDepartmentById(@PathVariable("id") Long id) {
		return service.getDepartmentById(id);
	}

	@GetMapping("/fetchByName/{departmentname}")
	@PreAuthorize("hasAnyRole('ADMIN','HR','MANAGER')")
	public Department getDepartmentByName(@PathVariable("departmentname") String name) {
		return repo.findByDepartmentName(name);
	}

	@DeleteMapping("/delete/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public String deletedDepartment(@PathVariable("id") Long id) {
		return service.deleteDepartmentById(id);
	}

	@PutMapping("/update/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public void updateDepartment(@PathVariable Long id, @RequestBody Department dept) {
		service.updateDepartment(id, dept);
	}

	@PostMapping("/save")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public void saveDepartment(@RequestBody Department dept) {
		service.saveDepartment(dept);
	}

	@PostMapping("/saveall")
	@PreAuthorize("hasAnyRole('ADMIN','HR')")
	public void saveDepartments(@RequestBody List<Department>  dept) {
		service.saveDepartments(dept);
	}
}
