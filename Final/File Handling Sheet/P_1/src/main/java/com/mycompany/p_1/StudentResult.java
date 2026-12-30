/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_1;

import java.io.FileWriter;

/**
 *
 * @author HP
 */
public class StudentResult {
    String name;
    double midMarks;
    double finalMarks;
    double assMarks;
    
    StudentResult(String name, double midMarks, double finalMarks, double assMarks) {
        this.name = name;
        this.midMarks = midMarks;
        this.finalMarks = finalMarks;
        this.assMarks = assMarks;
    }
    
    void checkResult() {
        double total = midMarks+finalMarks+assMarks;
        double percentage = (total/100) * 100;
        
        if(percentage>=80) {
            try {
                FileWriter f = new FileWriter("student.txt", true);
                
                f.write("Student name: " + name + "\n");
                f.write("Total: " + total + "\n");
                f.write("Percentage: " + percentage + "\n");
                System.out.println("Student information added successfully!");
                f.close();
            }
            catch(Exception e) {
                System.out.println(e);
            }
        }
        else {
            System.out.println("Percentage is below 80%. Student information not stored.");
        }
    }
}
