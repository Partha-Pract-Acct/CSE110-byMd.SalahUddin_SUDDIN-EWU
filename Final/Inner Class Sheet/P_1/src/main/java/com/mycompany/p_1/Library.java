/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_1;

/**
 *
 * @author HP
 */
public class Library {
    String libraryName;
    Library(String libraryName) {
        this.libraryName = libraryName;
    }
    
    class BookIssue {
        String bookName;
        double allowedDays, returnedDays, fineRate;
        BookIssue(String bookName, double allowedDays, double returnedDays, double fineRate) {
            this.bookName = bookName;
            this.allowedDays = allowedDays;
            this.returnedDays = returnedDays;
            this.fineRate = fineRate;
        }
        
        void cal() {
            double extraDays = returnedDays - allowedDays;
            System.out.println("Library: " + libraryName);
            System.out.println("Book: " + bookName);
            
            if(extraDays>0) {
                double fine = extraDays * fineRate;
                System.out.println("Fine: " + fine + " Tk");
            }
            else {
                System.out.println("No Fine");
            }
        }
    }
}
