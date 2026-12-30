/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_10;

/**
 *
 * @author HP
 */
public class DeluxeRoom extends HotelRoom {
    double breakfastCharge;
    
    public DeluxeRoom(String roomNumber, String gustName, double numberOfNight, double breakfastCharge) {
        super(roomNumber, gustName, numberOfNight);
        this.breakfastCharge = breakfastCharge;
    }
    
    @Override
    double calculateBill() {
        return ((pricePerNight * numberOfNight) + (breakfastCharge * numberOfNight));
    }
}
