package com.jobPortal.job_portal.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobPortal.job_portal.Entity.Admin;
import com.jobPortal.job_portal.Enum.Role;

@Repository
public interface AdminRepository extends JpaRepository<Admin, Long>{
	
         Admin findByEmail(String email);
         List <Admin> findByRole(Role role);      
}

