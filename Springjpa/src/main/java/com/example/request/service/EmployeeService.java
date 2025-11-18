package com.example.request.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.request.Repository.EmployeeRepository;
import com.example.request.entites.Employee;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository emp;
	
	public List<Employee> getAllEmp(){
		
		List<Employee> list = emp.findAll();
		return list;
		
	}
	
	public Employee getEmpoyeebyid(int id){
		
		return emp.findById(id).orElse(null);
		
		
	}
	
	
	

}

