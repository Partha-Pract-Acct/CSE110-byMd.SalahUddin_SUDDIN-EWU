/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.question_1;

/**
 *
 * @author HP
 */
public class Vehicle {
    String id, name;
    double base;
    
    Vehicle(String id, String name, double base) {
        this.id = id;
        this.name = name;
        this.base = base;
    }
    
    double cal() {
        return base;
    }
    
    void display() {
        System.out.println("Vehicle ID: " + id);
        System.out.println("Driver Name: " + name);
        System.out.println("Total Bill: " + cal());
    }
}
