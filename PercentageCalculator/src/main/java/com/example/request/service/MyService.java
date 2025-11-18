package com.example.request.service;

import org.springframework.stereotype.Service;

@Service
public class MyService {
	
	
	public double percent(double marks1,double marks2, double marks3) {
	 double sum = marks1 + marks2 + marks3;
	 return sum/3;
		
	}

}
