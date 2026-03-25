package com.aadiandjava.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name="students")
@Data
public class Student
{
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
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
