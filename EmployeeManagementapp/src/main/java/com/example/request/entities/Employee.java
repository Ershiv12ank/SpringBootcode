package com.example.request.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "employee")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String department;
    private String city;
    private String company;
    private String state;
    private String country;
    private int age;
    private int experience;

    // Use LocalDate for proper date handling
    private LocalDate dateofbirth;
    private LocalDate dateofjoining;

    // ✅ Default constructor (required by JPA)
    public Employee() {}

    // ✅ Parameterized constructor
    public Employee(String name, String department, String city, String company, String state, String country,
                    int age, int experience, LocalDate dateofbirth, LocalDate dateofjoining) {
        this.name = name;
        this.department = department;
        this.city = city;
        this.company = company;
        this.state = state;
        this.country = country;
        this.age = age;
        this.experience = experience;
        this.dateofbirth = dateofbirth;
        this.dateofjoining = dateofjoining;
    }

    // ✅ Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getState() { return state; }
    public void setState(String state) { this.state = state; }

    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }

    public LocalDate getDateofbirth() { return dateofbirth; }
    public void setDateofbirth(LocalDate dateofbirth) { this.dateofbirth = dateofbirth; }

    public LocalDate getDateofjoining() { return dateofjoining; }
    public void setDateofjoining(LocalDate dateofjoining) { this.dateofjoining = dateofjoining; }
}
