/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_10;

/**
 *
 * @author HP
 */
public class StandardRoom extends HotelRoom {
    
    public StandardRoom(String roomNumber, String gustName, double numberOfNight) {
        super(roomNumber, gustName, numberOfNight);
    }
    
    @Override
    double calculateBill() {
        return pricePerNight * numberOfNight;
    }
}
