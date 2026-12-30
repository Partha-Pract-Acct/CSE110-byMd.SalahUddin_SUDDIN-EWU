/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_2;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_2 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter your account number: ");
        String acc = input.next();
        
        System.out.println("Enter withdraw amount: ");
        double withdraw = input.nextDouble();
        
        WithdrawCalculation c = new WithdrawCalculation(acc, 5000, withdraw);
        
        c.withdraw();
    }
}
