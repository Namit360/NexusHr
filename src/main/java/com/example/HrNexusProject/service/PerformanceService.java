package com.example.HrNexusProject.service;

import java.util.List;

import com.example.HrNexusProject.model.Performance;

public interface PerformanceService {
	public Performance savePerformance(Performance perf);
	public List<Performance> getAllPerformance();
	public Performance getPerformanceById(Long id);
	public void updatePerformance(Long id, Performance performance);
	public List<Performance> savePerformances(List<Performance> perf);
}