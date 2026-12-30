/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_7;

/**
 *
 * @author HP
 */
public class MovieTicket {
    private String movieType;
    private int age;
    
    private double ticketPrice = 500;
    
    public MovieTicket(String movieType, int age) {
        this.age = age;
        this.movieType = movieType;
    }
    
    public double calculatePrice() {
        double bill;
        
        if (age>0 && age<=5)
            bill = ticketPrice*0;
        else if (age>=6 && age<=12)
            bill = ticketPrice - (ticketPrice*0.5);
        else if (age>=13 && age<=59)
            bill = ticketPrice;
        else
            bill = ticketPrice - (ticketPrice*0.3);
        
        return bill;
    }
}
