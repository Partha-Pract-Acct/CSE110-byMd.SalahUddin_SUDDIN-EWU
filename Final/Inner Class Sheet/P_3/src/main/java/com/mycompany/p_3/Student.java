/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_3;

/**
 *
 * @author HP
 */
public class Student {
    String studentName;
    Student(String studentName) {
        this.studentName = studentName;
    }
    
    class Course {
        String courseName;
        double mid, finalExam, assignment;
        Course(String courseName, double mid, double finalExam, double assignment) {
            this.courseName = courseName;
            this.mid = mid;
            this.finalExam = finalExam;
            this.assignment = assignment;
        }
        
        void cal() {
           double total = mid + finalExam + assignment;

            System.out.println("Student Name: " + studentName);
            System.out.println("Course: " + courseName);
            System.out.println("Mid: " + mid);
            System.out.println("Final: " + finalExam);
            System.out.println("Assignment: " + assignment);
            System.out.println("Total Marks: " + total); 
        }
    }
}
