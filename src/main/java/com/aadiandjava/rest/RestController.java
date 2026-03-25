package com.aadiandjava.rest;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.aadiandjava.dto.StudentDto;
import com.aadiandjava.entity.Student;
import com.aadiandjava.service.StudentService;

@org.springframework.web.bind.annotation.RestController
@RequestMapping("/api/v1/student")
public class RestController 
{
	
	private final StudentService studentService;
	
	public RestController(StudentService studentService)
	{
		this.studentService=studentService;
	}
	
	@PostMapping("/save")
	public ResponseEntity<StudentDto> saveStudent(@RequestBody StudentDto studentdto)
	{
      StudentDto savedStudent=studentService.saveStudent(studentdto);
      
      return new ResponseEntity<StudentDto>(savedStudent,HttpStatus.CREATED); 
	}
	
	@GetMapping("/all")
	public ResponseEntity<List<Student>> getAllStudents()
	{
		List<Student> students=studentService.getAllStudents();
		
		return new ResponseEntity<List<Student>>(students,HttpStatus.OK);
	}
	
	@GetMapping("/byId/{id}")
	public ResponseEntity<Student> getStudentById(@PathVariable Integer id)
	{
		Student studentById=studentService.getStudentById(id);
		
		return new ResponseEntity<Student>(studentById,HttpStatus.OK);
	}

}
