/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question_2;

/**
 *
 * @author HP
 */
public class StandardRoom extends HotelRoom {
    String type;
    double bill;
    double discount;
    int flag = 0;
    
    public StandardRoom(String id, String name, double days, String type) {
        super(id, name, days);
        this.type = type;
    }
    
    @Override
    double cal() {
        if(type.equals("standard")) {
            bill = 2000 + (serviceCharge*days);
        }
        else if(type.equals("deluxe")) {
            bill = 3500 + (serviceCharge*days);
        }
        
        if(days>5) {
            discount = bill*0.1;
            flag = 1;
            bill = bill- discount;
        }
        
        return bill;
    }
    
    @Override
    void display() {
        System.out.println("Guest ID: " + id);
        System.out.println("Guest Name: " + name);
        System.out.println("Total Bill: " + cal());
        System.out.println("Type: " + type);
        if(flag == 1) {
            System.out.println("Discount: " + discount);
        }
    }
}
