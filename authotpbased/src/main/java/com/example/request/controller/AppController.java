package com.example.request.controller;

import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.request.Service.AppService;
import com.example.request.entity.AppUser;

@Controller
public class AppController {

    @Autowired
    private AppService appService;

    // --- pages (GET) ---
    @GetMapping("/")
    public String home() {
        return "index";          // src/main/resources/templates/index.html
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login";          // src/main/resources/templates/login.html
    }



    // --- actions (POST) ---
    @PostMapping("/userlogin")
    public String login(
            @RequestParam("uname") String name,
            @RequestParam("upassword") String password) {

        AppUser user = appService.getByName(name);

        if (user == null) {
            // user not found
            return "credintial";
        }

        // null-safe check
        if (Objects.equals(user.getPassword(), password)) {
            // successful login -> use redirect (Post/Redirect/Get)
            return "welcome";
        } else {
            // wrong password
            return "invalid";
        }
    }

    @RequestMapping("/register")
    public String register(
            @RequestParam("uname") String name,
            @RequestParam("ucity") String city,
            @RequestParam("umail") String email,
            @RequestParam("uphone") String phone,
            @RequestParam("upassword") String password) {

        AppUser user = new AppUser(name, city, email, phone, password);
        AppUser savedUser = appService.register(user);

        if (savedUser != null) {
            // registration successful -> show login page
            return "login";
        } else {
            // registration failed -> return to index (or show an error)
            return "/";
        }
    }
}
