/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_7;

/**
 *
 * @author HP
 */
public class SalaryCalculation {
    
    void calculate() {
        int salary = 30000;
        
        double bonous = (salary * 15) / 100;
        
        double totalSalary = salary + bonous;
        
        System.out.println("Bonous: " + bonous);
        System.out.println("Total salary: " + totalSalary);
    }
}
