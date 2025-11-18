package com.example.request.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.request.Service.fullnameService;

@Controller
@RequestMapping("/api")
public class ClientController {
	
	fullnameService ser;

    //@Autowired
	public ClientController(fullnameService ser) {
		this.ser = ser;
	}
	
	@GetMapping("/display")
	public String DisplayFullname(@RequestParam String firstName,@RequestParam String lastName,Model m) {
		 String fullName = ser.display(firstName, lastName);
		m.addAttribute("fullname",fullName);
		return "result";
	}
	

}
