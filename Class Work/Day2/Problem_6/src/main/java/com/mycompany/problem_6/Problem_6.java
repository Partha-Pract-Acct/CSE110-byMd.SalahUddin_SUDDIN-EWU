/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_6;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_6 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter the camera price: ");
        double camera = input.nextDouble();
        
        System.out.println("Enter the memory card price: ");
        double memory = input.nextDouble();
        
        System.out.println("Enter the laptop price: ");
        double laptop = input.nextDouble();
        
        DELPurchaseCalculator c = new DELPurchaseCalculator(camera, memory, laptop);
        c.totalBill();
        
        /* c.vatCalculate();
        c.discountCalculate(); */ // we can also use them to call the vatAmount and discount
        
        System.out.println("Camera price: " + camera);
        System.out.println("Per memory card price: " + memory);
        System.out.println("Vat amount: " + c.vatAmount);
        System.out.println("Discount applied: " + c.discount);
        System.out.println("The final amount payable: " + c.totalBill());
    }
}
