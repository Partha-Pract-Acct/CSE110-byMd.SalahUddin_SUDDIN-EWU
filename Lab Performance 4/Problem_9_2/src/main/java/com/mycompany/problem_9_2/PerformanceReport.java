/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_9_2;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class PerformanceReport {
    Scanner s = new Scanner(System.in);
    int[] rollNumber;
    ArrayList<Integer> marks = new ArrayList<Integer>();
    
    public void inputStudents() {
        System.out.println("Enter number of students: ");
        int n = s.nextInt();
        
        rollNumber = new int[n];
        
        for(int i=0; i<n; i++) {
            System.out.println("Enter roll number");
            rollNumber[i] = s.nextInt();
            
            System.out.println("Enter marks: ");
            marks.add(s.nextInt());
        }
    }
    
    public void display() {
        System.out.println("Roll number\tMarks");
        
        for(int i=0; i<rollNumber.length; i++) {
            System.out.println(rollNumber[i] + "\t\t" + marks.get(i));
        }
    }
    
    public void average() {
        double total = 0;
        
        for(double marks:marks) {
            total += marks;
        }
        double avg = total/marks.size();
        System.out.println("Class average: " + avg);
    }
}
