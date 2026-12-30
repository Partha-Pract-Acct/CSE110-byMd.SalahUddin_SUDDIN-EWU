/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_6_1;

/**
 *
 * @author HP
 */
public class Problem_6_1 {

    public static void main(String[] args) {
        double camera = 60000;
        double memory = 2500;
        double laptop = 80500;
        DELPurchaseCalculator c = new DELPurchaseCalculator(camera, memory, laptop); //importing values to the object directly
        c.totalBill();
        
        /* c.vatCalculate();
        c.discountCalculate(); */ // we can also use them to call the vatAmount and discount
        
        System.out.println("Camera price: " + camera);
        System.out.println("Memory price card: " + c.memoryPrice);
        System.out.println("Vat amount: " + c.vatAmount);
        System.out.println("Discount applied: " + c.discount);
        System.out.println("The final amount payable: " + c.totalBill()); 
    }
}
