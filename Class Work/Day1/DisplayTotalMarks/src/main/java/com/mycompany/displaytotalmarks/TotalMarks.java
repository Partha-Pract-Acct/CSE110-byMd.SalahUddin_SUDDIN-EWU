/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.displaytotalmarks;

/**
 *
 * @author HP
 */
public class TotalMarks {
    
    void calculate() {
        int quiz1 = 10;
        int quiz2 = 12;
        double mid = 22.4;
        double avg, total;
        
        avg = (quiz1 + quiz2) / 2;
        total = avg + mid;
        
        System.out.println("Total marks: " + total);
    }
}
