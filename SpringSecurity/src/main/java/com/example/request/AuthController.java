package com.example.request;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AuthController {
	
	@GetMapping("/radha")
	public String Confidince() {
		return "radhaimg";
	}

}
