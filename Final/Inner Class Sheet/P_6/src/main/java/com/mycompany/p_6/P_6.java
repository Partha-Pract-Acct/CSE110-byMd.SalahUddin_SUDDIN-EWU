/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_6;

/**
 *
 * @author HP
 */
public class P_6 {

    public static void main(String[] args) {
        Hotel h = new Hotel();
        
        Hotel.Guest g = h.new Guest(205, "Rimi", 2500, 4);
        
        System.out.println("Room Number: " + g.roomNum);
        System.out.println("Guest Name: " + g.name);
        System.out.println("Rent per Night: " + g.perNight);
        System.out.println("Stayed Nights: " + g.stayNight);
        System.out.println("Total Rent: " + g.cal());
    }
}
