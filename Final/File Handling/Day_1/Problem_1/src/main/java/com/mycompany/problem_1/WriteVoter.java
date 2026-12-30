/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

import java.io.FileWriter;

/**
 *
 * @author HP
 */
public class WriteVoter {
    String name;
    int age;
    
    WriteVoter(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    void voteCheck() {
        if(age>=18) {
            try {
                FileWriter f = new FileWriter("vote.txt");
                f.write("Name: " + name + "\n" + "Age: " + age);
                System.out.println("Your name and age added in the database");
                f.close();
            }
            catch(Exception e) {
                System.out.println(e);
            }
        }
        else {
            System.out.println("You are not eligible!");
        }
    }
}
