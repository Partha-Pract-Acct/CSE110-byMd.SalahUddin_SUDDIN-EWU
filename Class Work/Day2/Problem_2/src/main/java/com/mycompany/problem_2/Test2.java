/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_2;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Test2 {

    int age;

    void ageCalculator() {
        System.out.println("Please input your age");

        Scanner input = new Scanner(System.in);
        age = input.nextInt();

        if (age >= 18) {
            System.out.println("You are Eligible for vote");
        } else {
            System.out.println("You are Not Eligible for vote");
        }
    }
}
