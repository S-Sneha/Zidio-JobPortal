package com.jobPortal.job_portal.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jobPortal.job_portal.DTO.StudentDTO;
import com.jobPortal.job_portal.Entity.Student;
import com.jobPortal.job_portal.Repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository studentRepository;
	
	
	public StudentDTO createStudent(StudentDTO dto) {
		
		Student student = new Student(
				dto.id,dto.name,dto.email,dto.phone,dto.qualification,dto.yearOfPassing, dto.collegeName,dto.universityName,dto.resumeURL);
			
		Student saved = (Student)studentRepository.save(student);
		return mapToDTO(saved);
	}
	
	public StudentDTO updateStudent(Long id, StudentDTO dto) {
      
        Student existing = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        existing.setName(dto.name);
        existing.setEmail(dto.email);
        existing.setPhone(dto.phone);
        existing.setQualification(dto.qualification);
        existing.setYearOfPassing(dto.yearOfPassing);
        existing.setCollegeName(dto.collegeName);
        existing.setUniversityName(dto.universityName);
        existing.setResumeURL(dto.resumeURL);
        
        Student saved = studentRepository.save(existing);
        return mapToDTO(saved);
    }

	public StudentDTO getStudentByEmail(String email) {
		Student student = studentRepository.findByEmail(email).orElseThrow(()-> new RuntimeException("Student not found"));
		 return mapToDTO(student);
		
	}
	public StudentDTO getStudentById(Long id) {
		Student student = studentRepository.findById(id).orElseThrow(()-> new RuntimeException("Student not found"));
		 return mapToDTO(student);
	}
	

	private StudentDTO mapToDTO(Student student) {
		return  new StudentDTO(
				student.getId(),
				student.getName(),
				student.getEmail(),
				student.getPhone(),
				student.getQualification(),
				student.getYearOfPassing(),
				student.getCollegeName(),
				student.getUniversityName(),
				student.getResumeURL());
				
		
	}
}


