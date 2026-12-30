/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_9;

/**
 *
 * @author HP
 */
public class MobilePackage {
    private double balance;
    private double choice;
    
    public MobilePackage(double balance, double choice) {
        this.balance = balance;
        this.choice = choice;
    }

    public void buyPackage() {
        if (choice == 1)
        {
            if (balance >= 300) {
                balance = balance - 300;
                System.out.println("Selected Package: 10 GB");
                System.out.println("Remaining Balance: " + balance);
            } else {
                System.out.println("Insufficient balance.");
            }
        }

        else if (choice == 2)
        {
            if (balance >= 500) {
                balance = balance - 500;
                System.out.println("Selected Package: 20 GB");
                System.out.println("Remaining Balance: " + balance);
            } else {
                System.out.println("Insufficient balance.");
            }
        }

        else if (choice == 3)
        {
            if (balance >= 800) {
                balance = balance - 800;
                System.out.println("Selected Package: 50 GB");
                System.out.println("Remaining Balance: " + balance);
            } else {
                System.out.println("Insufficient balance.");
            }
        }

        else
        {
            System.out.println("Invalid package choice.");
        }
    }
}
