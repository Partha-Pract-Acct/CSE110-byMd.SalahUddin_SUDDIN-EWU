/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_5;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Result {
    int quiz;
    int mid;
    int finalExam;
    int lab;
    
    void calculate() {
        System.out.println("Please enter your marks: ");
        
        Scanner input = new Scanner(System.in);
        
        System.out.println("Please enter your quiz marks: ");
        quiz = input.nextInt();
        
        System.out.println("Please enter your mid marks: ");
        mid = input.nextInt();
        
        System.out.println("Please enter your final marks: ");
        finalExam = input.nextInt();
        
        System.out.println("Please enter your lab marks: ");
        lab = input.nextInt();
        
        int total = quiz + mid + finalExam + lab;
        
        if(total>=80 && total<=100) {
            System.out.println("A+");
        }
        else if(total>=75 && total<=80) {
            System.out.println("A");
        }
        else if(total>=70 && total<=75) {
            System.out.println("A-");
        }
        else if(total<70) {
            System.out.println("Fail");
        }
        else {
            System.out.println("Something wrong!");
        }
    }
}
