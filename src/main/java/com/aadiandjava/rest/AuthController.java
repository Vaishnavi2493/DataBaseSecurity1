package com.aadiandjava.rest;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.aadiandjava.entity.User;
import com.aadiandjava.repo.UserRepository;

@org.springframework.web.bind.annotation.RestController
@RequestMapping("/auth")
public class AuthController 
{  
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	BCryptPasswordEncoder bCryptPasswordEncoder;
	
	@PostMapping("/create-user")
	public ResponseEntity<User> createusers(@RequestBody User user)
	{
		user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
		
		if(user.getUsername().equals("VishwasPatil") || user.getUsername().equals("GaneshSir"))
		{
			user.setRole("ADMIN");
		}
		else
		{
			user.setRole("USER");
	
		}
		
		User savedUser=userRepository.save(user);
		
		return new ResponseEntity<User>(savedUser,HttpStatus.CREATED);
	}

}
