/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_2;

/**
 *
 * @author HP
 */
public class Employee {
    String name, employeeId;
    double basicSalary;
    
    Employee(String name, String employeeId, double basicSalary) {
        this.name = name;
        this.employeeId = employeeId;
        this.basicSalary = basicSalary;
    }
    
    double calculateSalary() {
        return basicSalary;
    }
    
    void displayInfo() {
        System.out.println("Employee name: " + name);
        System.out.println("Employee name: " + employeeId);
        System.out.println("Employee name: " + calculateSalary());
    }
}
