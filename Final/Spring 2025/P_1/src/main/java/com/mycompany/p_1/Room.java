/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_1;

/**
 *
 * @author HP
 */
public class Room {
    int roomNumber;
    Room(int roomNumber) {
        this.roomNumber = roomNumber;
    }
    
    class Occupant {
        String name;
        Occupant(String name) {
            this.name = name;
        }
        
//        void display() {
//            System.out.println("Name: " + name + "\n" +
//            "Room Number: " + roomNumber);
//        }
    }
}
