package com.example.HrNexusProject.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.HrNexusProject.dto.AuthResponse;
import com.example.HrNexusProject.dto.ForgotPassword;
import com.example.HrNexusProject.dto.LoginRequest;
import com.example.HrNexusProject.dto.RegisterRequest;
import com.example.HrNexusProject.dto.ResetPassword;
import com.example.HrNexusProject.service.implementation.AuthServiceImplementation;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/user_auth")
@RequiredArgsConstructor
public class UserAuthController {
	@Autowired
	private AuthServiceImplementation userService;
	
	@PostMapping("/register")
	public ResponseEntity<AuthResponse>regiter(@RequestBody RegisterRequest register){
		
		return ResponseEntity.ok(userService.register(register));
	}
	
	@PostMapping("/login")
	public ResponseEntity<String>login(@RequestBody LoginRequest login){
		return ResponseEntity.ok(userService.login(login));
	}
	
	@PostMapping("/forgot_password")
	public ResponseEntity<String>forgotPassword(@RequestBody ForgotPassword forgot_pass_word){
		userService.forgotPassword(forgot_pass_word);
		return ResponseEntity.ok("Reset password link sent over on your registered email");
	}
	
	@PostMapping("/reset_password")
	public ResponseEntity<String>resetPassword(@RequestBody ResetPassword reset_password ){
		userService.resetPassword(reset_password);
		return ResponseEntity.ok("Password reset successfully");
		
	}
	
	@PostMapping("/logged_out")
	public ResponseEntity<String> loggedOut(HttpServletRequest request){
		return ResponseEntity.ok(userService.loggedOut(request));
	}
}