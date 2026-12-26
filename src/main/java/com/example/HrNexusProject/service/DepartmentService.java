package com.example.HrNexusProject.service;

import java.util.List;

import com.example.HrNexusProject.model.Department;

public interface DepartmentService {
	public Department saveDepartment(Department dept);
	public List<Department> getAllDepartment();
	public Department getDepartmentById(Long id);
	public String deleteDepartmentById(Long id);
	public void updateDepartment(Long id, Department dept);
	public List<Department> saveDepartments(List<Department> dept);
}