package com.example.HrNexusProject.service;

public interface EmailService {
	public void sendResetPasswordEmail(String recepientEmail,String token);
	public String sendNotification(String recepientEmail,String subject,String body); 
}