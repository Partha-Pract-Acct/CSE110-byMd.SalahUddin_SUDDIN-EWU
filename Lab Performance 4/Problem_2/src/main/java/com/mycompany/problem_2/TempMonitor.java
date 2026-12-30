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
public class TempMonitor {
    double[] temp = new double[7];
    
    public void input() {
        Scanner s = new Scanner(System.in);
        
        for(int i=0; i<temp.length; i++) {
            System.out.println("please enter day " + (i+1) + " temperature: ");
            temp[i] = s.nextDouble();
        }
    }
    
    public void display() {
        for(int i=0; i<temp.length; i++) {
            System.out.println("Day " + (i+1) + ": " + temp[i]);
        }
    }
    
    
    public void hottestDay() {
        double max = temp[0];
        
        for(int i=1; i<temp.length; i++) {
            if(temp[i]>max) {
                max = temp[i];
            }
        }
        for(int i=0; i<temp.length; i++) {
            if(temp[i]==max)
                System.out.print("Hottest Day: " + (i+1) + " ");
        }
        System.out.println();
    }
    
    
    public void coldestDay() {
        double min = temp[0];
        
        for(int i=1; i<temp.length; i++) {
            if(temp[i]<min)
                min = temp[i];
        }
        for(int i=0; i<temp.length; i++) {
            if(temp[i]==min)
                System.out.print("Coldest Day: " + (i+1) + " ");
        }
        System.out.println();
    }
    
    public void tempCount() {
        double count = 0;
        
        for(int i=0; i<temp.length; i++) {
            if(temp[i]>35)
                count++;
        }
        System.out.println("About 35: " + count);
    }
}
