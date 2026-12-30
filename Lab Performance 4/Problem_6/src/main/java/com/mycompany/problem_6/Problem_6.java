/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_6;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_6 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        AttendanceTracker a = new AttendanceTracker();
        
        int choice = 0;
        
         while (choice != 4) {
            System.out.println("\n1. Add Present Student");
            System.out.println("2. Remove Absent Student");
            System.out.println("3. Display Total Present Students");
            System.out.println("4. Exit");
            System.out.print("Enter choice: ");

            choice = s.nextInt();

            if (choice == 1) {
                System.out.print("Enter student name: ");
                String name = s.next();
                a.addStudent(name);
            }
            else if (choice == 2) {
                System.out.print("Enter absent student name: ");
                String name = s.next();
                a.removeStudent(name);
            }
            else if (choice == 3) {
                a.displayStudent();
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
