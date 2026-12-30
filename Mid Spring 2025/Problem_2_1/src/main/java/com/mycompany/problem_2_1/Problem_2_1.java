/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_2_1;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_2_1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Create an array for 10 Mobile objects
        Mobile[] mobiles = new Mobile[10];

        // Input information for 10 mobiles
        for (int i = 0; i < 10; i++) {
            mobiles[i] = new Mobile();

            System.out.println("Enter details for Mobile " + (i + 1));

            System.out.print("Enter brand: ");
            String brand = sc.nextLine();

            System.out.print("Enter model: ");
            String model = sc.nextLine();

            System.out.print("Enter price: ");
            double price = sc.nextDouble();
            sc.nextLine();

            mobiles[i].setInfo(brand, model, price);
            System.out.println();
        }

        // Display information for all 10 mobiles
        System.out.println("===== Mobile Details =====");

        for (int i = 0; i < 10; i++) {
            System.out.println("Mobile " + (i + 1) + ":");
            mobiles[i].display();
            System.out.println();
        }
    }
}
