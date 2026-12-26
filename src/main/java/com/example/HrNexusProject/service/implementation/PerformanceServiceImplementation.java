package com.example.HrNexusProject.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HrNexusProject.model.Performance;
import com.example.HrNexusProject.repository.PerformanceRepository;
import com.example.HrNexusProject.service.PerformanceService;

@Service
public class PerformanceServiceImplementation implements PerformanceService {
	
	@Autowired
	private PerformanceRepository repo;

	@Override
	public List<Performance> getAllPerformance() {
		return repo.findAll();
	}

	@Override
	public Performance getPerformanceById(Long id) {
		Optional<Performance> opt = repo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}else {
			return null;
		}
	}

	@Override
	public void updatePerformance(Long id,Performance performance) {
		 Performance perf = repo.findById(id).orElse(null);
		 perf.setRating(perf.getRating());
		 perf.setComments(performance.getComments());
		 perf.setReviewDate(performance.getReviewDate());
		 repo.save(perf);
	}

	@Override
	public Performance savePerformance(Performance perf) {
		return repo.save(perf);
	}

	@Override
	public List<Performance> savePerformances(List<Performance> perf) {
		return repo.saveAll(perf);
	}
}
