package com.jobPortal.job_portal.DTO;

import com.jobPortal.job_portal.Enum.Role;

public class AdminDTO {

	  public Long id;
	  public String name;
	  public String email;
	  public Role role;
	  public boolean active;
	  public boolean blocked;
		
	  public AdminDTO() {}
	  
		public AdminDTO(Long id, String name, String email, Role role, boolean active, boolean blocked ) {
			this.id= id;
			this.name = name;
			this.email= email;
			this.role = role;
			this.active = active;
			this.blocked = blocked;
		}		
}