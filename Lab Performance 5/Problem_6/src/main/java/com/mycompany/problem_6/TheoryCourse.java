/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_6;

/**
 *
 * @author HP
 */
public class TheoryCourse extends Course {
    double feePerCredit;
    
    public TheoryCourse(String couseCode, String courseTitle, double credit, double feePerCredit) {
        super(couseCode, courseTitle, credit);
        this.feePerCredit = feePerCredit;
    }
    
    @Override
    double calculateTuitionFee() {
        return credit * feePerCredit;
    }
}
