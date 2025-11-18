package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	@Autowired
	private Veichal ref;
	public void greet() {
		System.out.println("Welcome to kodnest");
	}
	
	void pr() {
		ref.drive();
	}


	// constructor injection
	//@Autowired
//	public Student(Bike ref) {
//		this.ref = ref;
//	}
	
	// setter injection
//	@Autowired
//	public void setRef(Bike ref) {
//		this.ref = ref;
//	}
	
	
  
}
