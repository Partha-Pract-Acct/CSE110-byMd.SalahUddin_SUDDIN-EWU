/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.problem_4;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_4 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        ReservationSystem bus = new ReservationSystem();

        int choice = 0;

        while (choice!=4) {
            System.out.println("1. Book a Seat");
            System.out.println("2. Cancel Booking");
            System.out.println("3. Display Available Seats");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = s.nextInt();

            switch (choice) {
                case 1:
                    bus.bookSeat(s);
                    break;

                case 2:
                    bus.cancelBooking(s);
                    break;

                case 3:
                    bus.displayAvailableSeats();
                    break;

                case 4:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        s.close();

            /*choice = s.nextInt();

            if (choice == 1) {
                bus.bookSeat(s);
            } else if (choice == 2) {
                bus.cancelBooking(s);
            } else if (choice == 3) {
                bus.displayAvailableSeats();
            } else if (choice == 4) {
                System.out.println("Thank you!");
            } else {
                System.out.println("Invalid choice!");
            }
        }*/
    }
}
