package com.example.springhomeworkdi.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.springhomeworkdi.service.UserService;

@Controller
public class UserController {
	
	private final UserService userService;
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	@GetMapping("/users/register")
	@ResponseBody
	public String register(@RequestParam String name) {
		userService.register(name);
		return "登録完了";
	}

}
