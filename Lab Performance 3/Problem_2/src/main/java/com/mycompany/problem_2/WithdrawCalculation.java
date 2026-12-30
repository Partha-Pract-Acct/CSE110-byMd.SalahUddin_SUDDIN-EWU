/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_2;

/**
 *
 * @author HP
 */
public class WithdrawCalculation {
    private String accountNumber;
    private double balance;
    
    private double amount;
    
    public WithdrawCalculation(String accountNumber, double balance, double amount) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        
        this.amount = amount; 
    }
    
    public void withdraw() {
        if (amount <= 0)
            System.out.println("Invalid amount");
        else if (amount > balance)
            System.out.println("Insufficient balance");
        else
        {
            amount = balance - amount;
            
            System.out.println("Withdraw successfully");
            System.out.println("Remaining balance: " + amount);
        }
    }
}
