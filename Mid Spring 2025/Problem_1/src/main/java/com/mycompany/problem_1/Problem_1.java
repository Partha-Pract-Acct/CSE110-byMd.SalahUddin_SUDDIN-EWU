/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class Problem_1 {

    public static void main(String[] args) {
        ElectricityBill e = new ElectricityBill("Partha", 4, true);
        e.calculateBill();
        e.displayBill();
    }
}
