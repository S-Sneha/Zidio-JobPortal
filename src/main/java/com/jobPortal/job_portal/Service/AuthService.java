package com.jobPortal.job_portal.Service;


import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.jobPortal.job_portal.DTO.AuthResponse;
import com.jobPortal.job_portal.DTO.LoginRequest;
import com.jobPortal.job_portal.DTO.RegisterRequest;
import com.jobPortal.job_portal.Entity.Admin;
import com.jobPortal.job_portal.Entity.User;
import com.jobPortal.job_portal.Repository.AdminRepository;
import com.jobPortal.job_portal.Repository.UserRepository;
import com.jobPortal.job_portal.Security.JWTUtil;


@Service
public class AuthService {
	
	@Autowired
	private UserRepository userRepository;
	
	@Autowired 
	private AdminRepository adminRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	@Autowired
	private JWTUtil jwtUtil;
	
	 @Transactional 
	 public AuthResponse register(RegisterRequest request) {
		 
		 User user = new User();
		 user.setName(request.name);
		 user.setEmail(request.email);
		 user.setPassword(passwordEncoder.encode(request.password));
		 user.setRole(request.role);
		 User savedUser=userRepository.save(user);
		 
		 Admin admin = new Admin();
		 admin.setName(savedUser.getName());
		 admin.setEmail(savedUser.getEmail());
		 admin.setRole(savedUser.getRole());
		 admin.setActive(true);
		 admin.setBlocked(false);
         adminRepository.save(admin);
		  
		 String token = jwtUtil.generateToken( user.getEmail(),user.getRole().name());
		 return  new AuthResponse(token,"User Registeration Successful");
		 
		  
	 }
	 
	 
	 public AuthResponse login(LoginRequest request) {
		 
		 User user = userRepository.findByEmail(request.email).orElseThrow(()-> new RuntimeException("User not found"));
		 
		 
		 if(!passwordEncoder.matches(request.password, user.getPassword()))
			 throw new RuntimeException("Invalid credentials");
		 
		 String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name());
		 return new AuthResponse(token,"Login Successful");
		 
		 
	 }
}


