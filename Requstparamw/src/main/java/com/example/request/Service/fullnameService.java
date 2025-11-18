package com.example.request.Service;

import org.springframework.stereotype.Service;


@Service
public class fullnameService {
    public String display(String firstName, String lastName) {
        return firstName + " " + lastName;
    }
}

