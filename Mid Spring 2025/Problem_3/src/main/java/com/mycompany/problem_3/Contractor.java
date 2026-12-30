/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class Contractor extends Employee {
    double  contractFee;
    
    public Contractor(String employeeId, String name, double basicSalary, double  contractFee) {
        super(employeeId, name, basicSalary);
        this.contractFee = contractFee;
    }
    
    @Override
    double calculateSalary() {
        return (basicSalary + contractFee);
    }
}
