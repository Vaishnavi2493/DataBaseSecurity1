package com.aadiandjava.serviceImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.aadiandjava.dto.StudentDto;
import com.aadiandjava.entity.Student;
import com.aadiandjava.exception.StudentNotFoundException;
import com.aadiandjava.repo.StudentRepository;
import com.aadiandjava.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService 
{
    
     private final StudentRepository studentRepository;
     public StudentServiceImpl(StudentRepository studentRepository)
     {
    	 this.studentRepository=studentRepository;
     }
     
     
	@Override
	public StudentDto saveStudent(StudentDto studentdto) 
	{
		Student student=new Student();
		
		student.setFirstName(studentdto.getFirstName());
		student.setLastName(studentdto.getLastName());
		student.setEmail(studentdto.getEmail());
		student.setPhoneNo(studentdto.getPhoneNo());
		student.setAddress(studentdto.getAddress());
		student.setGender(studentdto.getGender());
		student.setDateOfBirth(studentdto.getDateOfBirth());
		student.setCource(studentdto.getCource());
		student.setBranch(studentdto.getBranch());
		student.setYear(studentdto.getYear());
		student.setCollegeName(studentdto.getCollegeName());
		student.setPercentage(studentdto.getPercentage());
		student.setGrade(studentdto.getGrade());
		
		Student savedStudent=studentRepository.save(student);
		
		studentdto.setId(savedStudent.getId());
		studentdto.setFirstName(savedStudent.getFirstName());
		studentdto.setLastName(savedStudent.getLastName());
		studentdto.setEmail(savedStudent.getEmail());
		studentdto.setPhoneNo(savedStudent.getPhoneNo());
		studentdto.setAddress(savedStudent.getAddress());
		studentdto.setGender(savedStudent.getGender());
		studentdto.setDateOfBirth(savedStudent.getDateOfBirth());
		studentdto.setCource(savedStudent.getCource());
		studentdto.setBranch(savedStudent.getBranch());
		studentdto.setYear(savedStudent.getYear());
		studentdto.setCollegeName(savedStudent.getCollegeName());
		studentdto.setPercentage(savedStudent.getPercentage());
		studentdto.setGrade(savedStudent.getGrade());
		
		
		return studentdto;
	}


	@Override
	public List<Student> getAllStudents() {
		// TODO Auto-generated method stub
		return studentRepository.findAll();
	}


	@Override
	public Student getStudentById(Integer id)
	{
		Optional<Student> byId= studentRepository.findById(id);
		
		if(byId.isPresent())
		{
		Student student=byId.get();	
		
		return student;
		}
		throw new StudentNotFoundException("Student not Found at id: " +id);
	}

}
