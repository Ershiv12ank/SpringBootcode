package com.example.request.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.example.request.entites.Employee;
import com.example.request.service.EmployeeService;


@RestController
public class Employeecontroller {
	@Autowired
	EmployeeService empser;
	
	@GetMapping("/gerallemp")
	public List<Employee> getAllEmployee(){
		
		return empser.getAllEmp();
	}
	
	@GetMapping("/getbyid")
	public Employee getEmployeebyId(@PathVariable int id){
		
		return empser.getEmpoyeebyid(id);
	}

}
