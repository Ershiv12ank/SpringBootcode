package com.example.demo;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary
public class Car implements Veichal{

	@Override
	public void drive() {
		System.out.println("Student of kodnest Is driving a car");
		
	}

}
