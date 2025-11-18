package com.example.request.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.request.entites.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
