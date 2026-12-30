/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_4;

/**
 *
 * @author HP
 */
public class LibraryFine {
    double daysOverdue;
    double fine;
    
    LibraryFine(double daysOverdue) {
        this.daysOverdue = daysOverdue;
    }
    
    void addFine() throws FineException {
        if(daysOverdue < 0) {
            throw new FineException("Error: Fine cannot be negative!");
        }
        else {
            fine = daysOverdue*20;
            System.out.println("Fine added: " + fine);
        }
    }
}
