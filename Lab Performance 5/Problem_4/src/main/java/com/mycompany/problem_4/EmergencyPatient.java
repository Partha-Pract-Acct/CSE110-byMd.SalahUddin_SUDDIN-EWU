/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_4;

/**
 *
 * @author HP
 */
public class EmergencyPatient extends Patient {
    double serviceCharge;
    
    public EmergencyPatient(String id, String name, double age, double admissionFee, double serviceCharge) {
        super(id, name, age, admissionFee);
        this.serviceCharge = serviceCharge;
    }
    
    @Override
    double calculateFee() {
        return admissionFee + serviceCharge;
    }
}
