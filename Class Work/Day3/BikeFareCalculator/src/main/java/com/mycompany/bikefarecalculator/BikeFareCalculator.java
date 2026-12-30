/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bikefarecalculator;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class BikeFareCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter distance traveled (km):");
        double km = input.nextDouble();
        
        Bike bike = new Bike(50, 10, km);
        
        System.out.println("Total Fare: " + bike.calculateFare());
    }
}
