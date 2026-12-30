/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_10;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_10 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        RestaurantOrderSystem r = new RestaurantOrderSystem();
        
        int choice = 0;
        
        while (choice != 5) {
            System.out.println("\n1. Display Menu");
            System.out.println("2. Order Food");
            System.out.println("3. Remove Order");
            System.out.println("4. Show Bill");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = s.nextInt();
            s.nextLine();

            if (choice == 1) {
                r.displayMenu();
            } else if (choice == 2) {
                System.out.print("Enter food: ");
                String food = s.nextLine();
                r.order(food);
            } else if (choice == 3) {
                System.out.print("Enter food to remove: ");
                String food = s.nextLine();
                r.removeFood(food);
            } else if (choice == 4) {
                r.show();
            }
        }
    }
}
