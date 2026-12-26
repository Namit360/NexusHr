package com.example.HrNexusProject.service.implementation;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.example.HrNexusProject.model.EmailLogs;
import com.example.HrNexusProject.repository.EmailRepository;
import com.example.HrNexusProject.service.EmailService;

import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImplementation implements EmailService{

//	private static final Logger log = LoggerFactory.getLogger(EmailServiceImplementation.class);
	
	@Autowired
	private EmailRepository emailRepo;
	@Autowired
	private JavaMailSender javaMailSender;
	
	@Override
	public void sendResetPasswordEmail(String recepientEmail, String token) {
		// TODO Auto-generated method stub
		String resetLink= "http://localhost:6363/auth/reset-password?token"+token;
		SimpleMailMessage message= new SimpleMailMessage();
		message.setTo(recepientEmail);
		message.setSubject("Reset your password");
		message.setText("Click the link to reset your password:\n"+resetLink);
		javaMailSender.send(message);
		
	}
	@Override
	public String sendNotification(String recepientEmail, String subject, String body) {
		// TODO Auto-generated method stub
		boolean sentStatus= false;
		
		try {
			
			MimeMessage msg= javaMailSender.createMimeMessage();
			MimeMessageHelper helper= new MimeMessageHelper(msg,true);
			helper.setTo(recepientEmail);
			helper.setSubject(subject);
			helper.setText(body,true);
			
			javaMailSender.send(msg);
			
			sentStatus=true;
			
		} catch (Exception e) {
			sentStatus=false;
		}
		EmailLogs logs= new EmailLogs(recepientEmail,subject,body,sentStatus);
		emailRepo.save(logs);
		return sentStatus ?"Email sent successfully":"Email sending failed";
	}
	
//	@Value("${spring.mail.username}")
//	private String fromAddress;
//
//	public void sendResetPasswordEmail(String recepientEmail, String token) {
//
//		String resetLink = "http://localhost:6363/auth/reset-password?token="
//				+ URLEncoder.encode(token, StandardCharsets.UTF_8);
//
//		SimpleMailMessage message = new SimpleMailMessage();
//		message.setFrom(fromAddress);
//		message.setTo(recepientEmail);
//		message.setSubject("Reset your password");
//		message.setText("Click the link to reset your password:\n" + resetLink);
//
//		javaMailSender.send(message);
//	}
//
//	public String sendNotification(String recepientEmail, String subject, String body) {
//
//		boolean sentStatus = false;
//
//		try {
//			MimeMessage msg = javaMailSender.createMimeMessage();
//			MimeMessageHelper helper = new MimeMessageHelper(msg, true);
//			helper.setFrom(fromAddress);
//			helper.setTo(recepientEmail);
//			helper.setSubject(subject);
//			helper.setText(body, true);
//
//			javaMailSender.send(msg);
//			sentStatus = true;
//
//		} catch (Exception e) {
//			log.error("Failed to send email to {}", recepientEmail, e);
//		}
//
//		emailRepo.save(new EmailLogs(recepientEmail, subject, body, sentStatus));
//
//		return sentStatus ? "Email sent successfully" : "Email sending failed";
//	}

}
