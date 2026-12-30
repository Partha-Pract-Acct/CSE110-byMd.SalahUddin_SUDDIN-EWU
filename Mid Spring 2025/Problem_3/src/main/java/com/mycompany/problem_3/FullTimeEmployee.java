/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class FullTimeEmployee extends Employee {
    double performanceBonous;
    
    public FullTimeEmployee(String employeeId, String name, double basicSalary, double performanceBonous) {
        super(employeeId, name, basicSalary);
        this.performanceBonous = performanceBonous;
    }
    
    @Override
    double calculateSalary() {
        return (basicSalary + (performanceBonous * basicSalary));
    }
}
