/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.problem_9;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_9 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter your balance: ");
        double balance = input.nextDouble();
        
        System.out.println("Please select you package: ");
        double select = input.nextDouble();
        
        MobilePackage m = new MobilePackage(balance, select);
        
        m.buyPackage();
    }
}
