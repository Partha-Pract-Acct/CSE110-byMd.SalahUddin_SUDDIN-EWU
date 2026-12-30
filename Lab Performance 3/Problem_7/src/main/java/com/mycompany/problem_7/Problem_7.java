/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_7;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_7 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter movie type: ");
        String name = input.next();
        
        System.out.println("Enter your age: ");
        int age = input.nextInt();
        
        MovieTicket movie = new MovieTicket(name, age);
        
        System.out.println("Movie type: " + name);
        System.out.println("Final ticket price: " + movie.calculatePrice());
    }
}
