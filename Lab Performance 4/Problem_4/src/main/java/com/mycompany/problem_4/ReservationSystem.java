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
public class ReservationSystem {
    int[] seats = new int[20]; // 0 = Empty, 1 = Booked

    void bookSeat(Scanner s) {
        System.out.print("Enter seat number (1-20): ");
        int seat = s.nextInt();

        if (seat < 1 || seat > 20) {
            System.out.println("Invalid seat number!");
        } else if (seats[seat - 1] == 1) {
            System.out.println("Seat is already booked!");
        } else {
            seats[seat - 1] = 1;
            System.out.println("Seat booked successfully!");
        }
    }

    void cancelBooking(Scanner s) {
        System.out.print("Enter seat number to cancel (1-20): ");
        int seat = s.nextInt();

        if (seat < 1 || seat > 20) {
            System.out.println("Invalid seat number!");
        } else if (seats[seat - 1] == 0) {
            System.out.println("Seat is not booked!");
        } else {
            seats[seat - 1] = 0;
            System.out.println("Booking cancelled successfully!");
        }
    }

    void displayAvailableSeats() {
        int count = 0;

        System.out.println("Available seats:");

        for (int i = 0; i < seats.length; i++) {
            if (seats[i] == 0) {
                System.out.print((i + 1) + " ");
                count++;
            }
        }

        System.out.println("\nTotal available seats: " + count);
    }
}
