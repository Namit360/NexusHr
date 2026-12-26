package com.example.HrNexusProject.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HrNexusProject.model.Leave;
import com.example.HrNexusProject.repository.LeaveRepository;
import com.example.HrNexusProject.service.LeaveService;

@Service
public class LeaveServiceImplementation implements LeaveService {

	@Autowired
	private LeaveRepository repo;
	
	@Override
	public Leave applyLeave(Leave leave) {
		return repo.save(leave);
	}

	@Override
	public List<Leave> getAllLeave() {
		return repo.findAll();
	}

	@Override
	public Leave getLeaveById(Long id) {
		Optional<Leave> opt = repo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}else {
			return null;
		}
	}

	@Override
	public void updateLeave(Long id,Leave leave) {
		Leave leave1 = repo.findById(id).orElse(null);
		leave1.setStatus(leave.getStatus());
		leave1.setApprovedBy(leave.getApprovedBy());
		repo.save(leave1);
	}

	@Override
	public void applyLeaves(List<Leave> leaves) {
		    repo.saveAll(leaves);
	}	
}
