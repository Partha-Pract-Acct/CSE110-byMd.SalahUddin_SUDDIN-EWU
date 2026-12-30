/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_4_1;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_4_1 {

    public static void main(String[] args) {
       /* Scanner input = new Scanner(System.in);

        System.out.print("Enter customer name: ");
        String name = input.nextLine();

        System.out.print("Enter units consumed: ");
        int units = input.nextInt();

        System.out.print("Is payment late? (true/false): ");
        boolean late = input.nextBoolean();*/

        ElectricityBill bill = new ElectricityBill("Partha", 350, true);

        bill.displayBill();
    }
}
