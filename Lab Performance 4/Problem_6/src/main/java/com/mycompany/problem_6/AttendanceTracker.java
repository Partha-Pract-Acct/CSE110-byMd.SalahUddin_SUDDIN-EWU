/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_6;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class AttendanceTracker {
    ArrayList<String> student = new ArrayList<>();
    
    public void addStudent(String name) {
        student.add(name);
        System.out.println("Student attendance recorded");
    }
    
    public void removeStudent(String name) {
        if(student.remove(name))
            System.out.println("Student removed from attendance");
        else
            System.out.println("Student not found");
    }
    
    public void displayStudent() {
        System.out.println("Total Present students: ");
        System.out.println("Total present: " + student.size());
    }
}
