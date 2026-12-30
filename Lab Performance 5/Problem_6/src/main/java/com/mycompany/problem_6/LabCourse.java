/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_6;

/**
 *
 * @author HP
 */
public class LabCourse extends Course {
    double feePerCredit, labFee;
    
    public LabCourse(String couseCode, String courseTitle, double credit, double feePerCredit, double labFee) {
        super(couseCode, courseTitle, credit);
        this.feePerCredit = feePerCredit;
        this.labFee = labFee;
    }
    
    @Override
    double calculateTuitionFee() {
        return ((credit * feePerCredit) + labFee);
    }
}
