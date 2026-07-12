package com.example.springhomeworkdi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.springhomeworkdi.repository.UserRepository;

@Service
public class UserService {
	
	@Autowired
	private final UserRepository userRepository;
	private final MailService mailService;
	public UserService(UserRepository userRepository, MailService mailService) {
		this.userRepository = userRepository;
		this.mailService = mailService;
	}
	
	public void register(String name) {
		
		userRepository.save(name);
		mailService.sendWelcomeMail(name);
	}

}
