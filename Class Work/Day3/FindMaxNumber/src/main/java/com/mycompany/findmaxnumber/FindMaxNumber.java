/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.findmaxnumber;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class FindMaxNumber {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter first number: ");
        double num1 = input.nextDouble();
        
        System.out.println("Enter second number: ");
        double num2 = input.nextDouble();
        
        Calculate calculate = new Calculate(num1, num2);
        
        System.out.println("The Maximum number is: " + calculate.max());
    }
}
