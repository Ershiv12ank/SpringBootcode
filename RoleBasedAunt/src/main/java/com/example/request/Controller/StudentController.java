package com.example.request.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.request.entity.Student;
import com.example.request.service.StudentService;

@RestController
public class StudentController {

    @Autowired
    StudentService stdser;

    @GetMapping("/auth")
    public String verified(@RequestParam("username") String username,
                           @RequestParam("password") String password) {

        Student std = stdser.findByUsername(username);

        if (std == null) {
            return "User not found";
        }

        if (std.getUsername().equals(username) && std.getPassword().equals(password)) {

            if (std.getRole().equals("admin")) {
                return "Admin page";
            } else {
                return "User";
            }

        } else {
            return "Invalid user";
        }
    }

    }

