/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_2;

/**
 *
 * @author HP
 */
public class BankAccount {
    double balance, withdraw;
    
    BankAccount(double balance, double withdraw) {
        this.balance = balance;
        this.withdraw = withdraw;
    }
    
    void withdrawMoney() throws BankAccountException {
        if(balance<withdraw) {
            throw new BankAccountException("Insufficient balance. Short by" + (withdraw-balance));
        }
        else {
            System.out.println("Withdraw: " + withdraw);
            System.out.println("Remaining Balance: " + (balance - withdraw));
        }
    }
}
