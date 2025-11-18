package com.example.request.controler;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import com.example.request.service.MyService;

@Controller
public class MyController {
    private final MyService myser;

    public MyController(MyService myser) {
        this.myser = myser;
    }

    @RequestMapping("/per")
    public String displayPer(
        @RequestParam("roll") String rollnumber,
        @RequestParam("name") String name,
        @RequestParam("marks1") double marks,
        @RequestParam("marks2") double marks2,
        @RequestParam("marks3") double marks3,
        Model m
    ) {
        double percentage = myser.percent(marks, marks2, marks3);
        m.addAttribute("name", name);
        m.addAttribute("rollno", rollnumber);
        m.addAttribute("mark1", marks);
        m.addAttribute("mark2", marks2);
        m.addAttribute("mark3", marks3);
        m.addAttribute("percent", percentage);
        return "result";
    }

    @GetMapping("/")
    public String inter() {
        return "Home";
    }
}
