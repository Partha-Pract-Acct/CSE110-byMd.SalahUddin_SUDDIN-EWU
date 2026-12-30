/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.problem_11;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_11 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        BookTracker b = new BookTracker();

        int choice = 0;

        while (choice != 4) {
            System.out.println("\n1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = s.nextInt();
            s.nextLine();

            if (choice == 1) {
                System.out.print("Enter book name: ");
                String book = s.nextLine();

                System.out.print("Enter shelf number (1-3): ");
                int shelf = s.nextInt();
                s.nextLine();

                b.addBook(book, shelf);

            } else if (choice == 2) {
                System.out.print("Enter book name to remove: ");
                String book = s.nextLine();
                b.removeBook(book);

            } else if (choice == 3) {
                System.out.print("Enter book name to search: ");
                String book = s.nextLine();
                b.searchBook(book);

            } else if (choice == 4) {
                System.out.println("Program ended!");

            } else {
                System.out.println("Invalid choice!");
            }
        }
    }
}
