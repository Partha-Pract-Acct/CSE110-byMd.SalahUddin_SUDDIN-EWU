/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class StudentMarksAverage {
    
    void calculate() {
        int math = 85;
        int physics = 78;
        int english = 90;
        
        double avg = (math + physics + english) / 3.0;
        
        System.out.println("Average marks: " + avg);
    }
}
