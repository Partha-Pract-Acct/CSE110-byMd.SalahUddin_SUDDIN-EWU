/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_1;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_1 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter your name:");
        String name = input.next();
        
        System.out.println("Enter marks: ");
        double marks = input.nextDouble();
        
        StudentGradeCalculator c = new StudentGradeCalculator(name, marks);
        
        System.out.println("Your name is: " + name);
        System.out.println("Your marks: " + marks);
        System.out.println("Your grade: " + c.calculateGrade());
    }
}
