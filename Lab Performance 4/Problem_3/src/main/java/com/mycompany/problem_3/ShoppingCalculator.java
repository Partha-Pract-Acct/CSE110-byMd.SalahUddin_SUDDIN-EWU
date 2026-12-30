/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class ShoppingCalculator {
    double[] price = new double[5];
    public double bill;

    void input() {
        Scanner s = new Scanner(System.in);
        
        for (int i=0; i<price.length; i++) {
            System.out.println("Please enter " + (i + 1) + " item price: ");
            price[i] = s.nextDouble();
        }
    }

    void totalBill() {
        bill = 0;
        for (int i=0; i<price.length; i++) {
            bill += price[i];
        }
        //System.out.println("Total bill: " + bill);
    }

    void average() {
        double a;
        a = bill/price.length;
        System.out.println("Average bill: " + a);
    }
    
    void price() {
        if (bill>2000){
            bill = bill - (bill*0.1);
            System.out.println("Price after discount: " + bill);
        } 
        else {
            System.out.println("Total bill: " + bill);
        }           
    }
}
