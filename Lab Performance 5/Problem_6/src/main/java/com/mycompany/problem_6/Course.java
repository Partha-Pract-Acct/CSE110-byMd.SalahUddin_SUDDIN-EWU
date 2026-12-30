/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_6;

/**
 *
 * @author HP
 */
public class Course {
    String courseCode, courseTitle;
    double credit;
    
    Course(String courseCode, String courseTitle, double credit) {
        this.courseCode = courseCode;
        this.courseTitle = courseTitle;
        this.credit = credit;
    }
    
    double calculateTuitionFee() {
        return 0;
    }
    
    void displayInfo() {
        System.out.println("Course code: " + courseCode);
        System.out.println("Course title: " + courseTitle);
        System.out.println("Total tuition fee: " + calculateTuitionFee());
    }
}
