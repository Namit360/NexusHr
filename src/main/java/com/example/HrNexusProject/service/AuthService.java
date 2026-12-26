package com.example.HrNexusProject.service;

import com.example.HrNexusProject.dto.AuthResponse;
import com.example.HrNexusProject.dto.ForgotPassword;
import com.example.HrNexusProject.dto.LoginRequest;
import com.example.HrNexusProject.dto.RegisterRequest;
import com.example.HrNexusProject.dto.ResetPassword;

import jakarta.servlet.http.HttpServletRequest;

public interface AuthService {

	public AuthResponse register(RegisterRequest register);
	public String login(LoginRequest login);
	public void forgotPassword(ForgotPassword forgot_Pass_word);
	public void resetPassword(ResetPassword reset_password);
	public String loggedOut(HttpServletRequest request);
}