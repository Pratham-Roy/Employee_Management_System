package com.example.demo.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity

public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)//create unique value
    private int empid;
    @Column(nullable = false)
    private String firstname;
    private String lastname;
    private String designation;
    private double salary;
    public Employee() {}


}

