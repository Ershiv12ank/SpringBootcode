package com.example.web1;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/api")
public class MyController {
	
	@GetMapping("/user/detail/{firstname}/{lastname}/{age}")
	@ResponseBody
	public String detail(@PathVariable String firstname,@PathVariable String lastname,@PathVariable int age) {
	  return firstname + " " + lastname + " " + age ;	
	}
	

}
