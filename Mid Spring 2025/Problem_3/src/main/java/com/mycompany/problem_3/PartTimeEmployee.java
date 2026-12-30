/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class PartTimeEmployee extends Employee {
    double hoursWorked;
    double hourlyRate;
    
    public PartTimeEmployee(String employeeId, String name, double hoursWorked, double hourlyRate) {
        super(employeeId, name, -1);
        this.hoursWorked = hoursWorked;
        this.hourlyRate = hourlyRate;
    }
    
    @Override
    double calculateSalary() {
        return (hoursWorked * hourlyRate);
    }
}
