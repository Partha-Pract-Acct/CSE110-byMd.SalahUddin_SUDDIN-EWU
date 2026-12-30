/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_2;

/**
 *
 * @author HP
 */
public class Teacher extends Employee {
    double allowance1;
    
    public Teacher(String name, String employeeId, double basicSalary, double allowance1) {
        super(name, employeeId, basicSalary);
        this.allowance1 = allowance1;
    }
    
    @Override
    double calculateSalary() {
        return basicSalary + allowance1;
    }
}
