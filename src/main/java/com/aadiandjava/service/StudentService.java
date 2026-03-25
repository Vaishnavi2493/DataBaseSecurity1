package com.aadiandjava.service;

import java.util.List;
import java.util.Optional;

import com.aadiandjava.dto.StudentDto;
import com.aadiandjava.entity.Student;

public interface StudentService 
{
	
	public StudentDto saveStudent(StudentDto studentdto);
	
	List<Student>getAllStudents();
	
	Student getStudentById(Integer id);

}
