package com.example.HrNexusProject.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HrNexusProject.model.Employee;
import com.example.HrNexusProject.repository.EmployeeRepository;
import com.example.HrNexusProject.security.Role;
import com.example.HrNexusProject.service.EmployeeService;

@Service
public class EmployeeServiceImplementation implements EmployeeService{
	
	@Autowired
	private EmployeeRepository repo;

	private void normalizeRole(Employee emp) {
		if (emp.getRole() != null && !emp.getRole().trim().isEmpty()) {
			emp.setRole(Role.require(emp.getRole()).name());
		}
	}
	
	@Override
	public Employee saveEmployee(Employee emp) {
		normalizeRole(emp);
		return repo.save(emp);
	}

	@Override
	public List<Employee> getAllEmployee() {
		return repo.findAll();
	}

	@Override
	public Employee getEmployeeById(Long id) {
		
		Optional<Employee> opt = repo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}else {
			return null;
		}
	}

	@Override
	public String deleteEmployeeById(Long id) {
		repo.delete(getEmployeeById(id));
		return "Employee with id "+id+" is deleted";
	}

	@Override
	public void updateEmployee(Long id, Employee emp) {
		Employee empl = repo.findById(id).orElse(null);
		empl.setDepartmentId(emp.getDepartmentId());
		empl.setDesignation(emp.getDesignation());
		empl.setPhone(emp.getPhone());
		empl.setSalary(emp.getSalary());
		if (emp.getRole() != null && !emp.getRole().trim().isEmpty()) {
			empl.setRole(Role.require(emp.getRole()).name());
		}
		repo.save(empl);
	}

	@Override
	public List<Employee> saveEmployees(List<Employee> emp) {
		return repo.saveAll(emp);
	}

}