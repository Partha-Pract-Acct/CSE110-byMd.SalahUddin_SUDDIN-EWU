/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_2;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class ResultManagement {
    String name;
    double midMarks;
    double finalMarks;
    double assMarks;
    
    ResultManagement(String name, double midMarks, double finalMarks, double assMarks) {
        this.name = name;
        this.midMarks = midMarks;
        this.finalMarks = finalMarks;
        this.assMarks = assMarks;
    }
    
    void writeResult() {
        double total = midMarks+finalMarks+assMarks;
        double percentage = (total/100)*100;
        
        if(percentage>=80) {
            try {
                FileWriter f = new FileWriter("result.txt", true);
                f.write("Name: " + name + "\n" +
                        "Total Marks: " + total + "\n");
                System.out.println("Information added successfully");
                f.close();
            }
            catch(Exception e) {
                System.out.println(e);
            }
        }
        else {
            System.out.println("Percentage is below 80%. Student information not stored.");
        }
    }
    
    void readReasult() {
        try {
            File f = new File("result.txt");
            Scanner s = new Scanner(f);
            while(s.hasNextLine()) {
                String data = s.nextLine();
                System.out.println(data);
            }
            s.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
