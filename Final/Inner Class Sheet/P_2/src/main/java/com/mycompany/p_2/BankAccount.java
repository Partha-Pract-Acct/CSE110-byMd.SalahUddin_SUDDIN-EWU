/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_2;

/**
 *
 * @author HP
 */
public class BankAccount {
    double accountNumber;
    BankAccount(double accountNumber) {
        this.accountNumber = accountNumber;
    }
    
    class Transaction {
        double deposit, withdraw;
        Transaction(double deposit, double withdraw) {
            this.deposit = deposit;
            this.withdraw = withdraw;
        }
        
        void cal() {
            double balance = deposit - withdraw;

            System.out.println("Account Number: " + accountNumber);
            System.out.println("Deposit: " + deposit);
            System.out.println("Withdraw: " + withdraw);
            System.out.println("Remaining Balance: " + balance);
        }
    }
}
