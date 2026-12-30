/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question_2;

/**
 *
 * @author HP
 */
public class HotelRoom {
    String id, name;
    double days;
    double serviceCharge = 1000;
    
    HotelRoom(String id, String name, double days) {
        this.id = id;
        this.name = name;
        this.days = days;
    }
    
    double cal() {
        return 0;
    }
    
    void display() {
        System.out.println("Guest ID: " + id);
        System.out.println("Guest Name: " + name);
        System.out.println("Total Bill: " + cal());
    }
}
