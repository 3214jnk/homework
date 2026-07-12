package com.example.springhomeworkdi.service;

import org.springframework.stereotype.Service;

@Service
public class MailService {
	
	public void sendWelcomeMail(String name) {
		System.out.println(name + " さんに welcome メールを送信しました");
	}

}
