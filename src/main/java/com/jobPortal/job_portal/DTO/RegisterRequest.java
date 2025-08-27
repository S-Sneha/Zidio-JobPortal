package com.jobPortal.job_portal.DTO;

import com.jobPortal.job_portal.Enum.Role;

public class RegisterRequest {
   	public String name;
	public String email;
	public String password;
	public Role role;


public RegisterRequest(String name, String email, String password, Role role) {
	
	this.name=name;
	this.email=email;
	this.password=password;
	this.role=role;
}

}