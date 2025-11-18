package com.example.request.service;

import org.springframework.stereotype.Service;

import com.example.request.entity.User;
import com.example.request.repo.UserRepo;

@Service
public class UserService {
	
	UserRepo userRepo;
	public User getUser(int id) {
		return userRepo.findById(id).orElse(null);
	}
	
	public void save(User user) {
		userRepo.save(user);
	}

}
