/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_10;

/**
 *
 * @author HP
 */
public class HotelRoom {
    String roomNumber, guestName;
    double pricePerNight = 7000, numberOfNight;
    
    HotelRoom(String roomNumber, String guestName, double numberOfNight) {
        this.roomNumber = roomNumber;
        this.guestName = guestName;
        this.numberOfNight = numberOfNight;
    }
    
    double calculateBill() {
        return pricePerNight * numberOfNight;
    }
    
    void display() {
        System.out.println("Room number: " + roomNumber);
        System.out.println("Guest name: " + guestName);
        System.out.println("Total bil: " + calculateBill());
    }
}
