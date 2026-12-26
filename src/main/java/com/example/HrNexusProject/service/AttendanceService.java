package com.example.HrNexusProject.service;

import java.util.List;

import com.example.HrNexusProject.model.Attendance;

public interface AttendanceService {
	public Attendance saveAttendance(Attendance attendance);
	public List<Attendance> getAllAttendance();
	public Attendance getAttendanceById(Long id);
	public void updateAttendance(Long id, Attendance attendance);
	public List<Attendance> saveAttendances(List<Attendance> attendance);
}