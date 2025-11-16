package com.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.auth.repository.UserRepository;

@Service
public class CustomUserDetails {
	
	@Autowired
	private UserRepository userRepository;
	
	
	
	public CustomUserDetails(UserRepository userRepository) {
		super();
		this.userRepository = userRepository;
	}



	public int getUserId(String name) {
		return this.userRepository.findByUsername(name).getId();
	}
	

}
