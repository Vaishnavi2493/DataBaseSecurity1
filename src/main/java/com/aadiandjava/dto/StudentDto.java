package com.aadiandjava.dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data
public class StudentDto
{
	private Integer id;
	
	private String firstName;

	private String lastName;

	@Column(unique=true)
	private String email;

	private String phoneNo;

	private String address;

	private String gender;

	private String dateOfBirth;

	private String cource;

	private String branch;

	private String year;

	private String collegeName;

	private double percentage;

	private String grade;

}
