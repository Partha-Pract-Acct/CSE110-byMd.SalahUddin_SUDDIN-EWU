/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_6;

/**
 *
 * @author HP
 */
public class Employee {
    private String name;
    private double salary;
    private double yearOfService;
    
    public Employee(String name, double salary, double yearOfService) {
        this.name = name;
        this.salary = salary;
        this.yearOfService = yearOfService;
    }
    
    public double calculateBonus() {
        double total;
        
        if (yearOfService < 2)
            total = salary;
        else if (yearOfService<=4 && yearOfService>=2)
            total = salary + (salary*0.05);
        else if (yearOfService<=9 && yearOfService>=5)
            total = salary + (salary*0.1);
        else
            total = salary + (salary*0.2);
        
        return total;
    }
}
