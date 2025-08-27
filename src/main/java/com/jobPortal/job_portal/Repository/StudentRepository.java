package com.jobPortal.job_portal.Repository;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.jobPortal.job_portal.Entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long>{
  Optional<Student> findByEmail(String email);
  Optional<Student> findById(Long id);
}
