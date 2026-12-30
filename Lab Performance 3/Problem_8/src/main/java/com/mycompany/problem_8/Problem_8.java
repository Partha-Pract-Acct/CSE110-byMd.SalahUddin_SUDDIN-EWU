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
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter you SSC Gpa: ");
        double ssc = input.nextDouble();
        
        System.out.println("Enter you HSC Gpa: ");
        double hsc = input.nextDouble();
        
        System.out.println("Enter you admission marks: ");
        double admission = input.nextDouble();
        
        StudentAdmission student = new StudentAdmission(ssc, hsc, admission);
        
        student.checkEligibility();
    }
}
