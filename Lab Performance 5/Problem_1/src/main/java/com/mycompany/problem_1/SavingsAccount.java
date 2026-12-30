/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class SavingsAccount extends BankAccount {
    public double interest;

    public SavingsAccount(String accountNumber, String accountHolderName, double balance, double interest) {
        super(accountNumber, accountHolderName, balance);
        this.interest = interest;
    }
    
    public void calculateRate() {
        balance += balance*(interest/100);
    }
}
