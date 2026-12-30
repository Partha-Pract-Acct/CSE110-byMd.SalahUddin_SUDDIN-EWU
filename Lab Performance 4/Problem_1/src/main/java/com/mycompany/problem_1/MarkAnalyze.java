/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class MarkAnalyze {
    double[] marks = new double[10];
    
    public void input() {
        Scanner s = new Scanner(System.in);
        
        for(int i=0; i<marks.length; i++) {
            System.out.println("Please enter student " + (i+1) + (" marks: "));
            marks[i] = s.nextDouble();
        }
    }
    
    public void highestMark() {
        double highest = marks[0];
        
        for(int i=1; i<marks.length; i++) {
            if(marks[i]>highest)
                highest = marks[i];
        }
        System.out.println("Highest mark: " + highest);
    }
    
    public void lowestMark() {
        double lowest = marks[0];
        
        for(int i=0; i<marks.length; i++) {
            if(marks[i]<lowest)
                lowest = marks[i];
        }
        System.out.println("Lowest mark: " + lowest);
    }
    
    double avg;
    public void average() {
        double sum = 0;
        //double avg;
        
        for(int i=0; i<marks.length; i++) {
            sum += marks[i];
            avg = sum/marks.length;
        }
        System.out.println("Average marks: " + avg);
    }
}
