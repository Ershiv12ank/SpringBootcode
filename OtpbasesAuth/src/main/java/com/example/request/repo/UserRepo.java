package com.example.request.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.request.entity.User;

public interface UserRepo extends JpaRepository<User,Integer>{

}
