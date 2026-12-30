/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_9;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class PerformanceReport {
    int[] rollNumber = {10, 11, 12, 13, 14};
    ArrayList<Integer> marks = new ArrayList<Integer>();
    
    public void addMarks() {
        marks.add(85);
        marks.add(90);
        marks.add(75);
        marks.add(80);
        marks.add(95);
    }
    
    public void displayStudents() {
        System.out.println("Roll number\tMarks");
        
        for(int i=0; i<rollNumber.length; i++) {
            System.out.println(rollNumber[i] + "\t\t" + marks.get(i));
            
        }
    }
    
    public void average() {
        double total = 0;
        
        for(int marks:marks) {
            total += marks;
        }
        double avg = total/marks.size();
        System.out.println("Class average: " + avg);
    }
}
