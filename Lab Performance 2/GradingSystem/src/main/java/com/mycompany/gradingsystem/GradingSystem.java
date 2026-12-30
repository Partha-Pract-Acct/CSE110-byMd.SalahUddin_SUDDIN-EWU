/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.gradingsystem;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class GradingSystem {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter Quiz Marks (out of 20): ");
        double quiz = input.nextDouble();
        
        System.out.println("Enter Quiz Marks (out of 30): ");
        double midterm = input.nextDouble();
        
        System.out.println("Enter Quiz Marks (out of 20): ");
        double assignment = input.nextDouble();
        
        System.out.println("Enter Quiz Marks (out of 30): ");
        double finalExam = input.nextDouble();
        
        Student student = new Student(quiz, midterm, assignment, finalExam);
        
        System.out.println("Total Marks: " + student.calculateTotalMarks());
        System.out.println("Grade: " + student.getGrade());
    }
}
