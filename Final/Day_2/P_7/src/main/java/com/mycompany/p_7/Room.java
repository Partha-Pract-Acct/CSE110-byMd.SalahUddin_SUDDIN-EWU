/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_7;

/**
 *
 * @author HP
 */
public class Room {
    int roomNumber;
    int rent = 2500;
    
    Room(int roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    class Student {
        String name;
        
        Student(String name) {
            this.name = name;
        }
        
        void display() {
            System.out.println("Room: " + roomNumber + " - " + name +
                    " Rent: " + rent);
        }
    }
}
