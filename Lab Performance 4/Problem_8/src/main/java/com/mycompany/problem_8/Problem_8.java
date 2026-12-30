/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.problem_8;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_8 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        WatchList w = new WatchList();

        int choice = 0;

        while (choice != 4) {
            System.out.println("\n1. Add Movie");
            System.out.println("2. Mark Movie as Watched");
            System.out.println("3. Display Remaining Movies");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = s.nextByte();

            if (choice == 1) {
                System.out.print("Enter movie name: ");
                String name = s.next();
                w.addMovie(name);
            } else if (choice == 2) {
                System.out.print("Enter watched movie name: ");
                String name = s.next();
                w.movieWatched(name);
            } else if (choice == 3) {
                w.remainingMovie();
                w.totalMoviesLeft();
            } else if (choice == 4) {
                System.out.println("Program ended.");
            } else {
                System.out.println("Invalid choice!");
            }
        }

    }
}
