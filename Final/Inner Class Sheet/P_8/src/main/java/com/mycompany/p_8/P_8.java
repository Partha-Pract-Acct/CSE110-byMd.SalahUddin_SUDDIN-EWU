/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_8;

/**
 *
 * @author HP
 */
public class P_8 {

    public static void main(String[] args) {
        Mobile m = new Mobile("00");
        
        Mobile.Recharge r = m.new Recharge(500, 15);
        
        System.out.println("Mobile Number: " + m.number);
        System.out.println("Recharge Amount: " + r.amount);
        System.out.println("VAT: " + r.vat + "%");
        System.out.println("Total Payment: " + r.cal());

    }
}
