/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_2;

/**
 *
 * @author HP
 */
public class LibraryFine {
    double amount;
    LibraryFine(double amount) {
        this.amount = amount;
    }
    
    void addFile() throws NegativeFineException {
        if(amount<0) {
            throw new NegativeFineException("Error: Fine cannot be negative");
        }
        else {
            System.out.println("Successful");
        }
    }
}
