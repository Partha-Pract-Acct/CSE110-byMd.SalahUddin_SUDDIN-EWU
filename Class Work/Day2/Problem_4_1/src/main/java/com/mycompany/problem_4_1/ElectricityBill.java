/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_4_1;

/**
 *
 * @author HP
 */
public class ElectricityBill {
    private String customerName;
    private int units;
    private boolean latePayment;

    public ElectricityBill(String customerName, int units, boolean latePayment) {
        this.customerName = customerName;
        this.units = units;
        this.latePayment = latePayment;
    }

    public double calculateEnergyCharge() {
        double rate;

        if (units <= 75) {
            rate = 3.5;
        } else if (units <= 200) {
            rate = 5.0;
        } else {
            rate = 7.0;
        }

        return units * rate;
    }

    public double calculateVAT() {
        return calculateEnergyCharge() * 0.05;
    }

    public double calculateSubtotal() {
        return calculateEnergyCharge() + calculateVAT() + 30;
    }

    public double calculateTotal() {
        double total = calculateSubtotal();

        if (latePayment) {
            total += total * 0.02;
        }

        return total;
    }

    public void displayBill() {
        System.out.println("Customer: " + customerName);
        System.out.println("Units Consumed: " + units);
        System.out.println("Late Check: " + latePayment);
        System.out.printf("Total Payable: " + calculateTotal());
    }
}
