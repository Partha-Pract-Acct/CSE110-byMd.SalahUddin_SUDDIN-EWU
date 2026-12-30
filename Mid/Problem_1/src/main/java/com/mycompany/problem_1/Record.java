/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class Record {
    String name, id, type;
    double days, dailyCost;
    double finalBill;
    
    Record(String name, String id, String type, double days, double dailyCost) {
        this.name = name;
        this.id = id;
        this.type = type;
        this.days = days;
        this.dailyCost = dailyCost;
    }
    
    void cal() {
        double total = days*dailyCost;
        
        if(type.equals("general")) {
            total = total+500;
        }
        else if(type.equals("surgery")) {
            total = total+2000;
        }
        else if(type.equals("emergency")) {
            total = total+3000;
        }
        
        finalBill = total+(total*0.08);
        
        if(finalBill>20000) {
            finalBill = finalBill-(finalBill*0.05);
            System.out.println("Patient name: " + name);
            System.out.println("Patient id: " + id);
            System.out.println("Treatment type: " + type);
            System.out.println("Number of days admitted: " + days);
            System.out.println("Total bill: " + finalBill);
        }
        else {
            System.out.println("Patient name: " + name);
            System.out.println("Patient id: " + id);
            System.out.println("Treatment type: " + type);
            System.out.println("Number of days admitted: " + days);
            System.out.println("Total bill: " + finalBill);
        }
    }
}
