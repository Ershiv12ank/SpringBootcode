package com.example.request.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.request.EmployeeRepository.EmployeeRepo;
import com.example.request.entities.Employee;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepo empRepo;

    // ✅ Get all employees
    public List<Employee> getAllEmployees() {
        return empRepo.findAll();
    }

    // ✅ Get single employee by ID
    public Employee getEmployeeById(int id) {
        Optional<Employee> emp = empRepo.findById(id);
        return emp.orElse(null);
    }

    // ✅ Create new employee
    public Employee createEmployee(Employee emp) {
        return empRepo.save(emp);
    }

    // ✅ Update employee (check existence)
    public Employee updateEmployee(int id, Employee empDetails) {
        return empRepo.findById(id).map(emp -> {
            emp.setName(empDetails.getName());
            emp.setDepartment(empDetails.getDepartment());
            emp.setCity(empDetails.getCity());
            emp.setCompany(empDetails.getCompany());
            emp.setState(empDetails.getState());
            emp.setCountry(empDetails.getCountry());
            emp.setAge(empDetails.getAge());
            emp.setExperience(empDetails.getExperience());
            emp.setDateofbirth(empDetails.getDateofbirth());
            emp.setDateofjoining(empDetails.getDateofjoining());
            return empRepo.save(emp);
        }).orElse(null);
    }

    // ✅ Delete employee by ID
    public boolean deleteEmployeeById(int id) {
        if (empRepo.existsById(id)) {
            empRepo.deleteById(id);
            return true;
        }
        return false;
    }
}
