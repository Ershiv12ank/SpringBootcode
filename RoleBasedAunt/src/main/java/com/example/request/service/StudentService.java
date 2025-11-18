package com.example.request.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.request.Repository.StudentRepository;
import com.example.request.entity.Student;

@Service
public class StudentService {

    @Autowired
    StudentRepository stdrepo;

    public Student findByUsername(String username) {   // ✔ correct method
        return stdrepo.findByUsername(username);       // ✔ correct repository call
    }
}
