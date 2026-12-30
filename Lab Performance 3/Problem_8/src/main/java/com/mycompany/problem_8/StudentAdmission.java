/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_8;

/**
 *
 * @author HP
 */
public class StudentAdmission {
    private double sscGpa;
    private double hscGpa;
    private double admissionMarks;

    public StudentAdmission(double sscGpa, double hscGpa, double admissionMarks) {
        this.sscGpa = sscGpa;
        this.hscGpa = hscGpa;
        this.admissionMarks = admissionMarks;
    }

    public void checkEligibility() {
        if (sscGpa >= 3.50 && hscGpa >= 3.50 && admissionMarks >= 40) 
            System.out.println("Student is eligible for admission.");
        else
        {
            System.out.println("Student is not eligible for admission.");

            if (sscGpa < 3.50)
                System.out.println("Reason: SSC GPA is below 3.50.");

            if (hscGpa < 3.50)
                System.out.println("Reason: HSC GPA is below 3.50.");

            if (admissionMarks < 40)
                System.out.println("Reason: Admission test marks are below 40.");
        }
    }
}
