/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_6;

/**
 *
 * @author HP
 */
public class ProjectCourse extends Course {
    double supervisionFee = 3000;
    
    public ProjectCourse(String couseCode, String courseTitle, double credit) {
        super(couseCode, courseTitle, credit);
    }
    
    @Override
    double calculateTuitionFee() {
        return supervisionFee;
    }
}
