package com.example.request.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.request.entity.User;
import com.example.request.service.UserService;



@Controller
public class UserController {
	
	UserService userser;
	@GetMapping("/signup")
	public String Insert(@RequestParam User user) {
		userser.save(user);
		return "";
	}
	
	@GetMapping("/get")
	public String getById(@RequestParam int id, Model model) {
		User use = userser.getUser(id);
		model.addAttribute("id", use.getId());
		model.addAttribute("name", use.getName());
		model.addAttribute("phone", use.getPhone());
		model.addAttribute("email", use.getEmail());
		model.addAttribute("password", use.getPassword());
				
		return "";
	}
	
	
	

}
