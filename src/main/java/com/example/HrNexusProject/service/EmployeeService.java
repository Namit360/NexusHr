package com.example.HrNexusProject.service;

import java.util.List;

import com.example.HrNexusProject.model.Employee;

public interface EmployeeService {

	public Employee saveEmployee(Employee emp);
	public List<Employee> getAllEmployee();
	public Employee getEmployeeById(Long id);	
	public String deleteEmployeeById(Long id);
	public void updateEmployee(Long id,Employee emp);
	public List<Employee> saveEmployees(List<Employee> emp);
}