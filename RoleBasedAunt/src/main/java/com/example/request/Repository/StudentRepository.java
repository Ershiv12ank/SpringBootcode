package com.example.request.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.request.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Integer> {

    Student findByUsername(String username); // <-- Correct method
}
