/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_6;

/**
 *
 * @author HP
 */
public class DELPurchaseCalculator {
    private double camera;
    private double memory;
    private double laptop;
    
    public double vatAmount;
    public double discount;
    
    public DELPurchaseCalculator(double camera, double memory, double laptop) {
        this.camera = camera;
        this.memory = memory;
        this.laptop = laptop;
    }
    
    public double vatCalculate() {
        double cameraWithMemory = camera + (memory*2);
        vatAmount = cameraWithMemory*0.25;
        double afterVat = cameraWithMemory + vatAmount;
        return afterVat;   
    }
    
    public double discountCalculate() {
        discount = laptop*0.65;
        double afterDiscount = laptop - discount;
        return afterDiscount;
    }
    
    public double totalBill() {
        return vatCalculate() + discountCalculate();
    }
}
