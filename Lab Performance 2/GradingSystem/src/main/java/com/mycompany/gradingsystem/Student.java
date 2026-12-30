/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gradingsystem;

/**
 *
 * @author HP
 */
public class Student {
    private double quiz;
    private double midterm;
    private double assignment;
    private double finalExam;
    
    public Student(double quiz, double midterm, double assignment, double finalExam) {
        this.quiz = quiz;
        this.midterm = midterm;
        this.assignment = assignment;
        this.finalExam = finalExam;
    }
    
    public double calculateTotalMarks() {
        return quiz + midterm + assignment + finalExam;
    }
    
    public String getGrade() {
        double total = calculateTotalMarks();
        
        if (total > 100 || total < 0)
            return "Invalid marks!";
        else if (total >= 90)
            return "A";
        else if (total >= 80)
            return "B";
        else if (total >= 70)
            return "C";
        else if (total >= 60)
            return "D";
        else
            return "F";
    }
}
