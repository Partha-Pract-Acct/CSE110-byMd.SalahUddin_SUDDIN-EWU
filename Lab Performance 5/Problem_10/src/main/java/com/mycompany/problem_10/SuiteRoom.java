/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_10;

/**
 *
 * @author HP
 */
public class SuiteRoom extends HotelRoom {
    double breakfastCharge, serviceCharge;
    
    public SuiteRoom(String roomNumber, String gustName, double numberOfNight, double breakfastCharge, double serviceCharge) {
        super(roomNumber, gustName, numberOfNight);
        this.breakfastCharge = breakfastCharge;
        this.serviceCharge = serviceCharge;
    }
    
    @Override
    double calculateBill() {
        return ((pricePerNight * numberOfNight) + (breakfastCharge * numberOfNight) + (serviceCharge * numberOfNight));
    }
}
