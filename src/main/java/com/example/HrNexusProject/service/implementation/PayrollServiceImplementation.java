package com.example.HrNexusProject.service.implementation;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.HrNexusProject.model.Payroll;
import com.example.HrNexusProject.repository.PayrollRepository;
import com.example.HrNexusProject.service.PayrollService;

@Service
public class PayrollServiceImplementation implements PayrollService{
	@Autowired
	private PayrollRepository repo;

	@Override
	public List<Payroll> getAllPayrolls() {
		return repo.findAll();
	}

	@Override
	public Payroll getPayrollById(Long id) {
		Optional<Payroll> opt = repo.findById(id);
		if(opt.isPresent()) {
			return opt.get();
		}else {
			return null;
		}
	}

	@Override
	public void updatePayroll(Long id, Payroll payroll) {
		Payroll pay = repo.findById(id).orElse(null);
		pay.setBasicSalary(payroll.getBasicSalary());
		pay.setAllowances(payroll.getAllowances());
		pay.setDeductions(payroll.getDeductions());
		pay.setTax(payroll.getTax());
		pay.setStatus(payroll.getStatus());
		repo.save(pay);
	}

	@Override
	public Payroll savePayroll(Payroll pay) {
		return repo.save(pay);
	}

	@Override
	public List<Payroll> savePayrolls(List<Payroll> pay) {
		return repo.saveAll(pay);
	}

}
