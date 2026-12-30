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
        Scanner input = new Scanner(System.in);
        
        System.out.println("Please enter your nbame: ");
        String name = input.next();
        
        System.out.println("Please enter your salary: ");
        double salary = input.nextDouble();
        
        System.out.println("How long have you been working? ");
        double year = input.nextDouble();
        
        Employee employee = new Employee(name, salary, year);
        
        System.out.println("Employee name: " + name);
        System.out.println("Final salary: " + employee.calculateBonus());
    }
}
