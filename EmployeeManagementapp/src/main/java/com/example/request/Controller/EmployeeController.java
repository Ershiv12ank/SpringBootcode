package com.example.request.Controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.example.request.entities.Employee;
import com.example.request.service.EmployeeService;

@RestController
@RequestMapping("/employee")
public class EmployeeController {

    @Autowired
    private EmployeeService empService;

    // ✅ Get all employees
    @GetMapping("/getall")
    public List<Employee> getAllEmployees() {
        return empService.getAllEmployees();
    }

    // ✅ Get employee by ID
    @GetMapping("/getbyid")
    public Employee getEmployeeById(@RequestParam("id") int id) {
        return empService.getEmployeeById(id);
    }

    // ✅ Delete employee by ID
    @GetMapping("/delete")
    public String deleteEmployee(@RequestParam("id") int id) {
        boolean deleted = empService.deleteEmployeeById(id);
        return deleted ? "Employee removed successfully!" : "Employee not found!";
    }

    // ✅ Insert new employee
    @GetMapping("/insert")
    public Employee insertEmployee(@RequestBody Employee emp) {
        return empService.createEmployee(emp);
    }

    // ✅ Update existing employee
    @GetMapping("/update")
    public Employee updateEmployee(@RequestParam("id") int id, @RequestBody Employee emp) {
        return empService.updateEmployee(id, emp);
    }
}
