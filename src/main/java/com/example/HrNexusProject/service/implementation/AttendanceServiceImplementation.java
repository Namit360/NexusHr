package com.example.HrNexusProject.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HrNexusProject.model.Attendance;
import com.example.HrNexusProject.repository.AttendanceRepository;
import com.example.HrNexusProject.service.AttendanceService;

@Service
public class AttendanceServiceImplementation implements AttendanceService{
	
	@Autowired
	private AttendanceRepository repo;

	@Override
	public Attendance saveAttendance(Attendance attendance) {
		return repo.save(attendance);
	}

	@Override
	public List<Attendance> getAllAttendance() {
		return repo.findAll();
	}

	@Override
	public Attendance getAttendanceById(Long id) {
		Optional<Attendance> opt = repo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}else {
			return null;
		}
	}

	@Override
	public void updateAttendance(Long id, Attendance attendance) {
		Attendance att = repo.findById(id).orElse(null);
		att.setStatus(attendance.getStatus());
		repo.save(att);		
	}

	@Override
	public List<Attendance> saveAttendances(List<Attendance> attendance) {
		return repo.saveAll(attendance);
	}

}
