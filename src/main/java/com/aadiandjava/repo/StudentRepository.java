package com.aadiandjava.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aadiandjava.entity.Student;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer>
{
 
}
