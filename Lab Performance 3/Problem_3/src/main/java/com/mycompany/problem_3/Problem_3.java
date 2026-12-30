/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_3;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_3 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter customer name: ");
        String name = input.next();
        
        System.out.println("Enter used unit: ");
        double unit = input.nextDouble();
        
        ElectricityBillCalculator c = new ElectricityBillCalculator(name , unit);
        
        System.out.println("Customer name: " + name);
        System.out.println("Used unit: " + unit);
        
        System.out.println("Total bill " + c.bill());
    }
}
