/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class VoterRegistration {
    double age;
    
    VoterRegistration(double age) {
        this.age = age;
    }
    
    void checkAge() throws AgeException {
        if(age<18) {
            throw new AgeException("Age must be 18+ to vote (given: " + age + ")");
        }
        else {
            System.out.println("Registration Successfull!");
        }
    }
}
