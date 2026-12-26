package com.example.HrNexusProject.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HrNexusProject.model.Department;
import com.example.HrNexusProject.repository.DepartmentRepository;
import com.example.HrNexusProject.service.DepartmentService;

@Service
public class DepartmentServiceImplementation implements DepartmentService{
	
	@Autowired
	private DepartmentRepository repo;

	@Override
	public Department saveDepartment(Department dept) {
		return repo.save(dept);
	}

	@Override
	public List<Department> getAllDepartment() {
		return repo.findAll();
	}

	@Override
	public Department getDepartmentById(Long id) {
		Optional<Department> opt = repo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}else {
			return null;
		}
	}

	@Override
	public String deleteDepartmentById(Long id) {
		repo.delete(getDepartmentById(id));
		return "deleted id"+id;
	}

	@Override
	public void updateDepartment(Long id, Department dept) {
		Department department = repo.findById(id).orElse(null);
		department.setDepartmentDesc(dept.getDepartmentDesc());
		department.setDepartmentName(dept.getDepartmentName());
		department.setManagerId(dept.getManagerId());
		repo.save(department);
	}

	@Override
	public List<Department> saveDepartments(List<Department> dept) {
		return repo.saveAll(dept);
	}

}
