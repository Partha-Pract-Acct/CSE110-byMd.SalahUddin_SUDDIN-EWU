/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_2;

/**
 *
 * @author HP
 */
public class LabAssistant extends Employee {
    double allowance3;
    
    public LabAssistant(String name, String employee, double salary, double allowance3) {
        super(name, employee, salary);
        this.allowance3 = allowance3;
    }
    
    @Override
    double calculateSalary() {
        return basicSalary + allowance3;
    }
}
