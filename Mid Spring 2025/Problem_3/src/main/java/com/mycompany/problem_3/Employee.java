/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class Employee {
    String employeeId, name;
    double basicSalary;
    
    Employee(String employeeId, String name, double basicSalary) {
        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }
    
    double calculateSalary() {
        return basicSalary;
    }
    
    void displayEmployeeDetails() {
        System.out.println("EmployeeID: " + employeeId);
        System.out.println("Employuee name: " + name);
        System.out.println("Total salary: " + calculateSalary());
    }
}
