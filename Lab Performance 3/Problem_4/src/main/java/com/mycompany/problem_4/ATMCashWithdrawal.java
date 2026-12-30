/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_4;

/**
 *
 * @author HP
 */
public class ATMCashWithdrawal {
    private double balance;
    private double amount;
    
    public ATMCashWithdrawal(double balance, double amount) {
        this.balance = balance;
        this.amount = amount;
    }
    
    void withdraw() {
        if (amount <= 0) 
            System.out.println("Amount must be greater than 0.");
        else if (amount % 500 != 0) 
            System.out.println("Amount must be a multiple of 500.");
        else if (amount > balance)
            System.out.println("Insufficient balance.");
        else
        {
            balance = balance - amount;
            System.out.println("Withdrawal amount: " + amount);
            System.out.println("Remaining balance: " + balance);
        }
    }
}
