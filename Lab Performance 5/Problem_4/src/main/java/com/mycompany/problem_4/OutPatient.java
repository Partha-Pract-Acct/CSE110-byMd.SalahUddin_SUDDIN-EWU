/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_4;

/**
 *
 * @author HP
 */
public class OutPatient extends Patient {
    double consultationCharges;
    
    public OutPatient(String id, String name, double age, double admissionFee, double consultationCharges) {
        super(id, name, age, admissionFee);
        this.consultationCharges = consultationCharges;
    }
    
    @Override
    double calculateFee() {
        return admissionFee + consultationCharges;
    }
}
