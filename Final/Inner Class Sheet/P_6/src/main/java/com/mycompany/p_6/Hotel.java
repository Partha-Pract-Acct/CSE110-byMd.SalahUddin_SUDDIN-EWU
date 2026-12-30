/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_6;

/**
 *
 * @author HP
 */
public class Hotel {
    class Guest {
        double roomNum;
        String name;
        double perNight;
        double stayNight;
        Guest(double roomNum, String name, double perNight, double stayNight) {
            this.roomNum = roomNum;
            this.name = name;
            this.perNight = perNight;
            this.stayNight = stayNight;
        }
        
        double cal() {
            return perNight * stayNight;
        }
    }
}
