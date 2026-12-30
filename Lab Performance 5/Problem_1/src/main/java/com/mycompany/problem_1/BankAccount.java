/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class BankAccount {
    public String accountNumber, accountHolderName;
    public double balance;
    
    public BankAccount(String accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }
    
    public void deposit(double amount){
        balance += amount;
        System.out.println("Your money is deposited");
    }
    
    public void withdraw(double amount) {
        if(balance>=amount) {
            balance -= amount;
            System.out.println("Your money is withdrawn");
        }
        else {
            System.out.println("Insufficient balance");
        }
    }
    
    public void displayAccountInfo() {
        System.out.println("Account number: " + accountNumber);
        System.out.println("Account namne: " + accountHolderName);
        System.out.println("Account balance: " + balance);
    }
}
