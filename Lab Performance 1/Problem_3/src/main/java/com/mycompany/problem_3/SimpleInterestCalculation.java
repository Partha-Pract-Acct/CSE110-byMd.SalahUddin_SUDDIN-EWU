/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class SimpleInterestCalculation {
    
    void calculate() {
        double principal = 10000;
        int rate = 5;
        int year = 2;
        
        double interest = (principal * rate * year) / 100.0;
        
        System.out.println("Simple Interest: " + interest);
    }
}
