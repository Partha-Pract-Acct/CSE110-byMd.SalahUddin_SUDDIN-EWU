/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_4;

/**
 *
 * @author HP
 */
public class Patient {
    String id, name;
    double age, admissionFee;
    
    Patient(String id, String name, double age, double admissionFee) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.admissionFee = admissionFee;
    }
    
    double calculateFee() {
        return admissionFee;
    }
    
    void displayPatient() {
        System.out.println("Patient ID: " + id);
        System.out.println("Patient Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Total Bill: " + calculateFee());
    }
}
