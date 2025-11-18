package com.example.web1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/api")
public class MyController {
	
	@GetMapping("/user/future/{birthYear}")
	@ResponseBody	
	public int getBirth(@PathVariable int birthYear) {
		return birthYear + 10;
	}

}
