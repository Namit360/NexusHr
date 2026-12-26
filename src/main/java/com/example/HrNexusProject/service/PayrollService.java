package com.example.HrNexusProject.service;

import java.util.List;

import com.example.HrNexusProject.model.Payroll;

public interface PayrollService {

	public Payroll savePayroll(Payroll pay);
	public List<Payroll> getAllPayrolls();
	public Payroll getPayrollById(Long id);
	public void updatePayroll(Long id, Payroll payroll);
	public List<Payroll> savePayrolls(List<Payroll> pay);
}
