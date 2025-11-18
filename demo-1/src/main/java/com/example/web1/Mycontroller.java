package com.example.web1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class Mycontroller {
	
	@GetMapping("/greet")
	@ResponseBody
	public String greet() {
		return "Welcome broo";
	}
	
	
	@GetMapping("/home")
	@ResponseBody
	public String WelcomeHome() {
		return "Welcome home EveryOne is waiting for you";
	}

}
