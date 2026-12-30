/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_4;

import java.io.FileWriter;

/**
 *
 * @author HP
 */
public class HotelReservation {
    String customerName;
    double roomRent;
    int nights;
    
    HotelReservation(String customerName, double roomRent, int nights) {
        this.customerName = customerName;
        this.roomRent = roomRent;
        this.nights = nights;
    }
    
    void reservationCheck() {

        double roomCharge = roomRent * nights;
        double vat = roomCharge * 0.12;
        double totalCharge = roomCharge + vat;

        if (totalCharge >= 15000) {

            try {
                FileWriter f = new FileWriter("hotel.txt", true);

                f.write("Customer Name: " + customerName + "\t");
                f.write("Nights: " + nights + "\t");
                f.write("Total Charge: " + totalCharge + "\n");

                System.out.println("Customer information added successfully!");

                f.close();
            }
            catch (Exception e) {
                System.out.println(e);
            }
        }
        else {
            System.out.println("Total charge is below 15000. Customer information not stored.");
        }
    }
}
