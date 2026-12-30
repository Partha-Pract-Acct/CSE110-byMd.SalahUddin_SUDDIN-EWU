/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arraymax_sum_avg_avgcount;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Calculate {
    double[] arr = new double[10];
    double sum;
    double avg;
    
    public void input() {
        Scanner s = new Scanner(System.in);
        for(int i=0; i<arr.length; i++) {
            System.out.println("Please enter the value of number " + (i+1) + " :");
            arr[i] = s.nextInt();
        }
    }
    
    void max() {
        double max = arr[0];
        for(int i=0; i<arr.length; i++) {
            if(arr[i]>max)
                max = arr[i];
        }
        System.out.println("The max is: " + max);
    }
    
    void sum() {
        sum = 0;
        for(int i=0; i<arr.length; i++) {
            sum += arr[i];
        }
        System.out.println("The sum is: " + sum);
    }
    
    void avg() {
        avg = sum/arr.length;
        System.out.println("The avg is: " + avg);
    }
    
    void countAverage() {
        double count = 0;
        
        for(double m:arr) { //we can use foreach loop when we are not working with index numbers
            if(m>avg) {
                count++;
            }
        }
        System.out.println("Larger than average: " + count);
    }
}
