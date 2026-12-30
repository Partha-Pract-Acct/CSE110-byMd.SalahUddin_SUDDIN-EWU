/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_5;

/**
 *
 * @author HP
 */
public class Room {
    double roomNumber;
    
    Room(double roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    class Occupant {
        String name;
        double month, perMonth, bill;
        
        Occupant(String name, double month, double perMonth) {
            this.name = name;
            this.month = month;
            this.perMonth = perMonth;
        }
        
        void display() {
            bill = month*perMonth;
            System.out.println("Room " + roomNumber + " is occupied by " + name);
            System.out.println("Total bill: " + bill);
        }
    }
}
