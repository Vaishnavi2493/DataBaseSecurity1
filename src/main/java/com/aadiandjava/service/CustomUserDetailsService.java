package com.aadiandjava.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.aadiandjava.entity.User;
import com.aadiandjava.repo.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService
{
	
	private final UserRepository userRepository;
	
	public CustomUserDetailsService(UserRepository userRepository)
	{
		this.userRepository=userRepository;
	}

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException
	{
		
		Optional<User> byUsername=userRepository.findByusername(username);
		
		if(byUsername.isPresent())
		{
			User dbuser=byUsername.get();
			
			return org.springframework.security.core.userdetails.User
					.withUsername(dbuser.getUsername())
					.password(dbuser.getPassword())
					.roles(dbuser.getRole())
					.build();
		}
		
		throw new UsernameNotFoundException("User Not Found With UserName: " +username);
	}

}
