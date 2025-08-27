package com.jobPortal.job_portal.Service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobPortal.job_portal.DTO.AdminDTO;
import com.jobPortal.job_portal.Entity.Admin;
import com.jobPortal.job_portal.Enum.Role;
import com.jobPortal.job_portal.Repository.AdminRepository;


@Service
public class AdminService {

	@Autowired
	private AdminRepository adminUserRepository;
	
	public List<AdminDTO>getAllUsers(){
		return adminUserRepository.findAll().stream().map(this::toDTO).collect(Collectors.toList());
	}


	
	public AdminDTO blockUser(Long id) {
		Admin user = adminUserRepository.findById(id).orElse(null);
		if(user!= null) {
		  user.setBlocked(true);
		  adminUserRepository.save(user);
		  return toDTO(user);
		}
		return null;
	}
	
	public AdminDTO unBlockUser(Long id) {
		Admin user = adminUserRepository.findById(id).orElse(null);
		if(user!= null) {
		  user.setBlocked(false);
		  adminUserRepository.save(user);
		  return toDTO(user);
		}
		return null;
	}
	
	
	public List<AdminDTO>getUserByRole(Role role){
		
		return adminUserRepository.findByRole(role).stream().map(this::toDTO)
				.collect(Collectors.toList());
	}
	
    public AdminDTO updateStatus(Long id, boolean isActive){
		
    	Admin user = adminUserRepository.findById(id).orElse(null);
		if(user==null) throw new RuntimeException("User not found");
		
		user.setActive(isActive);
		adminUserRepository.save(user);
		return toDTO(user);
	}
    
    // Adding a new user 
    public AdminDTO addAdmin(AdminDTO dto) {
        Admin admin = new Admin(dto.id, dto.name, dto.email,dto.role, dto.active, dto.blocked);
        
        Admin saved = adminUserRepository.save(admin);
        return toDTO(saved);
    }
    
    //Deleting an existing user
    public void deleteAdmin(Long id) {
        if (!adminUserRepository.existsById(id)) {
            throw new RuntimeException("Admin not found"); 
        }
        adminUserRepository.deleteById(id);
    }
    
    
    private AdminDTO toDTO(Admin admin) {
    	return new AdminDTO(admin.getId(),
    			            admin.getName(),
    			            admin.getEmail(),
    			            admin.getRole(),
    			            admin.isActive(), 
    			            admin.isBlocked());
    }
}
