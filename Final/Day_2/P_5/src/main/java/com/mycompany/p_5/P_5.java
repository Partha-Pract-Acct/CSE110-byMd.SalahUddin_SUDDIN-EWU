/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_5;

/**
 *
 * @author HP
 */
public class P_5 {

    public static void main(String[] args) {
        Room r = new Room(307);
        
        Room.Occupant o = r.new Occupant("Nusrat", 3, 4200);
        
        o.display();
    }
}
