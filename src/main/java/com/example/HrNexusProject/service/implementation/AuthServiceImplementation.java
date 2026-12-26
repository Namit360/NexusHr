package com.example.HrNexusProject.service.implementation;

import java.util.Date;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.HrNexusProject.dto.AuthResponse;
import com.example.HrNexusProject.dto.ForgotPassword;
import com.example.HrNexusProject.dto.LoginRequest;
import com.example.HrNexusProject.dto.RegisterRequest;
import com.example.HrNexusProject.dto.ResetPassword;
import com.example.HrNexusProject.model.UserAuth;
import com.example.HrNexusProject.repository.UserAuthRepository;
import com.example.HrNexusProject.security.JwtTokenUtil;
import com.example.HrNexusProject.security.TokenBlockService;
import com.example.HrNexusProject.service.AuthService;
import com.example.HrNexusProject.service.EmailService;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class AuthServiceImplementation implements AuthService{

	@Autowired
	private UserAuthRepository userRepo;
	
	@Autowired
	private JwtTokenUtil jwtToken;
	
	@Autowired
	private PasswordEncoder passwordEncode;
	
	@Autowired
	private EmailService emailService;
	
	@Autowired
	private TokenBlockService tokenBlock;

	@Override
	public AuthResponse register(RegisterRequest register) {
		// TODO Auto-generated method stub
		Optional<UserAuth>existUser=userRepo.findByUserEmail(register.userEmail);
		if(existUser.isPresent()) {
			throw new RuntimeException("User already exist");
		}
		UserAuth user= new UserAuth();
		user.setUserName(register.userName);
		user.setUserEmail(register.userEmail);
		user.setPhone(register.phone);
		user.setPassword(passwordEncode.encode(register.password));
		user.setRole(register.role);
		
		userRepo.save(user);
		
		String token =jwtToken.generateToken(user);
		
		return new AuthResponse(token,"User register successfully");
	}


	@Override
	public String login(LoginRequest login) {
		// TODO Auto-generated method stub
		UserAuth user= userRepo.findByUserEmail(login.userEmail)
	             .orElseThrow(()-> new RuntimeException("User not found") );

		if(!passwordEncode.matches(login.password, user.getPassword())) {
		throw new RuntimeException("Invalid credentials");
		}

		return jwtToken.generateToken(user);
		//return "Login successful";
	}

	@Override
	public void forgotPassword(ForgotPassword forgot_Pass_word) {
		// TODO Auto-generated method stub
		UserAuth user = userRepo.findByUserEmail(forgot_Pass_word.userEmail) 
		        .orElseThrow(()-> new RuntimeException("user not fond"));
		String token = UUID.randomUUID().toString();
		
		user.setResetToken(token);
		user.setResetTokenExpiry(new Date(System.currentTimeMillis()+ 15*60*1000));
		userRepo.save(user);
		
		emailService.sendResetPasswordEmail(forgot_Pass_word.userEmail, token);

	}

	@Override
	public void resetPassword(ResetPassword reset_password) {
		// TODO Auto-generated method stub
		UserAuth user= userRepo.findByResetToken(reset_password.token)
			      .orElseThrow(()-> new RuntimeException("Invalid token"));
	
		if(user.getResetTokenExpiry().before(new Date())) {
			throw new RuntimeException("Token got expired ");
		}
		user.setPassword(passwordEncode.encode(reset_password.newPassword));
		user.setResetToken(null);
		user.setResetTokenExpiry(null);
		userRepo.save(user);
	}

	@Override
	public String loggedOut(HttpServletRequest request) {
		// TODO Auto-generated method stub
		String header= request.getHeader("Authorization");
		String token= jwtToken.extractToken(header);
		
		if(token !=null) {
			tokenBlock.killingToken(token);
		}
		
		return "Logged Out Successfully";

	}
}