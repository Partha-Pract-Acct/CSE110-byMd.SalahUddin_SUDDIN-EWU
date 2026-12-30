/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class StudentGradeCalculator {
    private String name;
    private double marks;
    
    public StudentGradeCalculator(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }
    
    public String calculateGrade() {
        if (marks<=100 && marks>=80)
            return "A+";
        else if (marks<=79 && marks>=70)
            return "A";
        else if (marks<=69 && marks>=60)
            return "A-";
        else if (marks<=59 && marks>=50)
            return "B";
        else if (marks<=49 && marks>=40)
            return "C";
        else
            return "F";
    }
}
