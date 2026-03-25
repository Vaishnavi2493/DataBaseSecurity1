package com.aadiandjava.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.aadiandjava.entity.Student;
import com.aadiandjava.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> 
{
	
	Optional<User>findByusername(String username);

}
