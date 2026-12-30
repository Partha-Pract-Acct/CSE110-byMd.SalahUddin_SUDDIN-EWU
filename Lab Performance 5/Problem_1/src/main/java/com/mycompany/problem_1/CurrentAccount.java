/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class CurrentAccount extends BankAccount {
    public double limit;
    
    public CurrentAccount(String accountNumber, String accountHolderName, double balance, double limit) {
        super(accountNumber, accountHolderName, balance);
        this.limit = limit;
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
        System.out.println("Invalid amount");
    }
    else if (amount > limit) {
        System.out.println("Limit crossed! You cannot withdraw more than " + limit);
    }
    else if (balance >= amount) {
        balance -= amount;
        System.out.println("Your money is withdrawn");
    }
    else {
        System.out.println("Insufficient balance");
    }
    }
}
