/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sumcalcculation;

/**
 *
 * @author HP
 */
public class Calculate {
    private double num1;
    private double num2;
    
    public Calculate(double num1, double num2) {
        this.num1 = num1;
        this.num2 = num2;
    }
    
    public double sum() {
        return num1 + num2;
    }
}
