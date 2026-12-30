/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_2;

/**
 *
 * @author HP
 */
public class AdministrativeStaff extends Employee {
    double allowance2;
    
    public AdministrativeStaff(String name, String employee, double basicSalary, double allowance2) {
        super(name, employee, basicSalary);
        this.allowance2 = allowance2;
    }
    
    @Override
    double calculateSalary() {
        return basicSalary + allowance2;
    }
}
