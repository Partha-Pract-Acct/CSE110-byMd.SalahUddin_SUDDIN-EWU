/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_4;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class ElectricityBillCalculation {

    String name;
    double unit;
    boolean late;
    double bill;
    double total;

    void calculate() {
        Scanner input = new Scanner(System.in);

        System.out.println("Please enter your name: ");
        name = input.next();

        System.out.println("How much units consumed: ");
        unit = input.nextDouble();

        System.out.println("Are you late? ");
        late = input.nextBoolean();

        if (unit >= 0 && unit <= 75) {
            bill = unit * 3.5;
        } else if (unit >= 76 && unit <= 200) {
            bill = unit * 5.0;
        } else if (unit >= 201) {
            bill = unit * 7.0;
        } else {
            System.out.println("Invalid unit!");
        }

        bill = bill + (bill * 0.05);
        total = bill + 30;

        if (late) { // if (late == true)
            total = total + (total * 0.02);
        }

        System.out.println("Total payable: " + total);
    }
}
