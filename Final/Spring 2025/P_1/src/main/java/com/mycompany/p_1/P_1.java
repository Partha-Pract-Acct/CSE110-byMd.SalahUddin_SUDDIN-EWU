/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_1;

/**
 *
 * @author HP
 */
public class P_1 {

    public static void main(String[] args) {
        Room r = new Room(307);
        Room.Occupant o = r.new Occupant("Nusrat");
        
        System.out.println("Room: " + r.roomNumber + "\n" +
                "Name: " + o.name);
    }
}
