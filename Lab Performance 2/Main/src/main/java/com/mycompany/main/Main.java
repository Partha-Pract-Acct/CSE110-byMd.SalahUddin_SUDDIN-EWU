/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.main;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter the deposit amount: ");
        double deposit = input.nextDouble();
        
        System.out.println("Enter the withdraw amount: ");
        double withdraw = input.nextDouble();
        
        ATM atm = new ATM(5000, deposit, withdraw);
        
        System.out.println("After deposit: " + atm.deposit());
        System.out.println("Withdraw amount: " + withdraw);
        System.out.println("Current balance: " + atm.withdraw());
    }
}
