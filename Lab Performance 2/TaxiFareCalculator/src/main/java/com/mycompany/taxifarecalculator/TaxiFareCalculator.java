/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.taxifarecalculator;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class TaxiFareCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter distance traveled (km):");
        double km = input.nextDouble();
        
        Taxi taxi = new Taxi(50, 10, km);
        
        System.out.println("Total Fare: " + taxi.calculateFare());
    }
}
