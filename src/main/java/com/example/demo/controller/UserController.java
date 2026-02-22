package com.example.demo.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.service.UserService;

import java.util.*;

@RestController
@RequestMapping("/api")
public class UserController {

	UserService userService;
	
	public UserController(UserService userService) {
		this.userService = userService;
	}
	
	
	@PostMapping("/login")
	public Map<String, String> userLogin(@RequestBody Map<String, String> userData) {
		
		// Take out the data
		String name = userData.get("username");
		String pass = userData.get("password");
		
		boolean status = userService.validateUser(name, pass);
		
		Map<String, String> response = new HashMap<>();
		
		if(status == false) {
			response.put("Error", "Invalid User or Password");
		}
		else {
			response.put("Sucess","Login Sucessfull");
			response.put("Username", name);
			response.put("Password", pass);
		}
		
		return response;
	}
}
