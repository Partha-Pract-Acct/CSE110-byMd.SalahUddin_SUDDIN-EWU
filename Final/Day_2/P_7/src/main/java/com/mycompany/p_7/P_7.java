/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_7;

/**
 *
 * @author HP
 */
public class P_7 {

    public static void main(String[] args) {
        Room r1 = new Room(101);
        Room r2 = new Room(102);
        Room r3 = new Room(103);
        
        Room.Student s1 = r1.new Student("Rahim");
        Room.Student s2 = r2.new Student("Toma");
        Room.Student s3 = r3.new Student("Rafi");
        
        s1.display();
        s2.display();
        s3.display();
        
        double total = r1.rent + r2.rent + r3.rent;
        System.out.println("Total Rent Collected: " + total);
    }
}
