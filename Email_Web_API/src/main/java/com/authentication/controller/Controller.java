package com.authentication.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.authentication.service.EmailService;

@RestController
public class Controller {
	
	@Autowired
	private EmailService service;
	
	@GetMapping("/test")
	public String test() {
		return "this is Email api";
	}
	
	@GetMapping("/sendmail")
	public void sendMail() {
		System.out.println("----");
		String message="hello,I am deependra";
		String subject="subject";
		String to="deeputrivedi0409@gmail.com";
		
		service.sendEmail(subject, message, to);
		
		
	}
	

}
