/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.main;

/**
 *
 * @author HP
 */
public class ATM {
    private double iniBalance;
    private double depositAmount;
    private double withdrawAmount;
    
    private double balance;
    
    public ATM(double iniBalance, double depositAmount, double withdrawAmount) {
        this.iniBalance = iniBalance;
        this.depositAmount = depositAmount;
        this.withdrawAmount = withdrawAmount;
    }
    
    public double deposit() {
        return balance = iniBalance + depositAmount;
    }
    
    public double withdraw() {
        if (balance >= withdrawAmount)
            balance = balance - withdrawAmount;
        else
            System.out.println("Insufficient balance");
        
        return balance;
    }
    
    /*public double getBalance() {
        return balance;
    }*/  //Not used this method
}
