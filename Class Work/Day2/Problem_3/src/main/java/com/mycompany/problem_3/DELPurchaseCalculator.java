/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class DELPurchaseCalculator {

    double dslr = 60000;
    double memory = 2500;
    double laptop = 80500;

    void bill() {
        double dslrWithMemory = dslr + (memory * 2);
        double afterVat = dslrWithMemory + (dslrWithMemory * 0.25);
        double afterDiscount = laptop - (laptop * 0.65);

        double total = afterVat + afterDiscount;

        System.out.println("Total bill is: " + total);
    }
}
