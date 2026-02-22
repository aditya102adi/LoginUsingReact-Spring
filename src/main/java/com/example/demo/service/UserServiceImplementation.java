package com.example.demo.service;

import org.springframework.stereotype.Component;

import com.example.demo.entity.User;
import com.example.demo.repositry.UserRepo;

@Component
public class UserServiceImplementation implements UserService {
	
	UserRepo userRepo;
	
	public UserServiceImplementation(UserRepo userRepo) {
		this.userRepo = userRepo;
	}
	
	
	@Override
	public boolean validateUser(String username, String password) {
		
		User user = userRepo.findByName(username);
		
		if(user == null) return false;
		
		if(!user.getPassword().equals(password)) return false;
		
		return true;
	}
	
}
