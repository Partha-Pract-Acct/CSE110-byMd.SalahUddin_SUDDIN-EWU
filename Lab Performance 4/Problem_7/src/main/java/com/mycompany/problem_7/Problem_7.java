/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_7;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_7 {

    public static void main(String[] args) {
         Scanner s = new Scanner(System.in);
        
        ShoppingCart a = new ShoppingCart();
        
        int choice = 0;
        
         while (choice != 4) {
            System.out.println("\n1. Add product");
            System.out.println("2. Remove product");
            System.out.println("3. Display Total Present Students");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = s.nextInt();

            if (choice == 1) {
                System.out.print("Enter product name: ");
                String name = s.next();
                a.addStudent(name);
            }
            else if (choice == 2) {
                System.out.print("Enter removed item name: ");
                String name = s.next();
                a.removeProduct(name);
            }
            else if (choice == 3) {
                a.displayCart();
            }
            else if (choice == 4) {
                System.out.println("Thank you!");
            }
            else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
