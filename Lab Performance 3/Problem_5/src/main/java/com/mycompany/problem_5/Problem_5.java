/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_5;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_5 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Please enter the purchase amount: ");
        double amount = input.nextDouble();
        
        OnlineShoppingDiscount c = new OnlineShoppingDiscount(amount);
        
        System.out.println("Total bill is: " + c.calculateDiscount());
    }
}
