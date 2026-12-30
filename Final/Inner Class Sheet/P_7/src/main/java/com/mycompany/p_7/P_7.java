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
        Hospital h = new Hospital("City Hospital");
        
        Hospital.Patient p = h.new Patient("Karim", 1800, 5);
        
        System.out.println("Hospital: " + h.hosName);
        System.out.println("Patient Name: " + p.name);
        System.out.println("Daily Charge: " + p.dailyCharge);
        System.out.println("Stayed Days: " + p.stay);
        System.out.println("Total Bill: " + p.cal());
    }
}
