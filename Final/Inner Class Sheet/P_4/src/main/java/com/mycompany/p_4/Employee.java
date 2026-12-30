/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_4;

/**
 *
 * @author HP
 */
public class Employee {
    String id;
    Employee(String id) {
        this.id = id;
    }
    
    class Salary {
        double basic;
        double bonus;
        double tax;
        Salary(double basic, double bonus, double tax) {
            this.basic = basic;
            this.bonus = bonus;
            this.tax = tax;
        }
        
        double cal() {
            return basic + bonus - tax;
        }
    }
}
