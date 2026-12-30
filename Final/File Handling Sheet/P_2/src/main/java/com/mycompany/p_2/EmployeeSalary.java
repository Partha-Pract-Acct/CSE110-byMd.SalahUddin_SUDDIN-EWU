/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_2;

import java.io.FileWriter;

/**
 *
 * @author HP
 */
public class EmployeeSalary {
    String name;
    double basic;
    double bonous;
    
    EmployeeSalary(String name, double basic, double bonous) {
        this.name = name;
        this.basic = basic;
        this.bonous = bonous;
    }
    
    void check() {
        double grossSalary = basic+bonous;
        double tax = grossSalary*0.10;
        double netSalary = grossSalary - tax;
        
        if(netSalary>=50000) {
            try {
                FileWriter f = new FileWriter("employee.txt", true);
                
                f.write("Employee Name: " + name + "\n" +
                        "Basic Salary: " + basic + "\n" +
                        "Net Salary: " + netSalary + "\n");
                
                System.out.println("Employee information added successfully!");
                f.close();
            }
            catch(Exception e) {
                System.out.println(e);
            }
        }
        else {
            System.out.println("\"Net salary is below 50000. Employee information not stored.");
        }
    }
}
