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
        Solve s = new Solve("Bob", 280);
        
        try {
            System.out.println("Total bill: " + s.BillingSystem());
        }
        catch(UnitException e) {
            System.out.println(e);
        }
    }
}
