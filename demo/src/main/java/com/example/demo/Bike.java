package com.example.demo;

import org.springframework.stereotype.Component;

@Component
public class Bike implements Veichal{
	
	@Override
	public void drive() {
		System.out.println("After getting placed kodnest Student Ride the bike");
		
	}

}
