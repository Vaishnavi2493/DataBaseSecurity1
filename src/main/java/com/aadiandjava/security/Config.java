package com.aadiandjava.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.aadiandjava.service.CustomUserDetailsService;

@Configuration
@EnableWebSecurity
public class Config 
{
	
	private final CustomUserDetailsService customUserDetailsService;
	
	public Config(CustomUserDetailsService customUserDetailsService)
	{
		this.customUserDetailsService=customUserDetailsService;
	}
	
	@Bean
	public DaoAuthenticationProvider authenticateUser()
	{
		DaoAuthenticationProvider provider=new DaoAuthenticationProvider(customUserDetailsService);
		provider.setPasswordEncoder(encode());
		
		return provider;
	}
	
	
	@Bean
	public BCryptPasswordEncoder encode()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public SecurityFilterChain filterchain(HttpSecurity http)
	{
		 http
	        .csrf(csrf -> csrf.disable())
	        .authorizeHttpRequests(auth -> 
	        		
	        		
	        auth.requestMatchers("/api/v1/student/save").hasRole("ADMIN")
	        		
	        .requestMatchers("/auth/create-user").permitAll() 
	        
	        .requestMatchers("/api/v1/student/all").hasAnyRole("USER","ADMIN")
	        
	        .requestMatchers("/api/v1/student/byId/**").hasAnyRole("USER","ADMIN")
//	            .anyRequest().authenticated()
	        )
	        .httpBasic(Customizer.withDefaults());

		
		return http.build();
		
		
	}

}
