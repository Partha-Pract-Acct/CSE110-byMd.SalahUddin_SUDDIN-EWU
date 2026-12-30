/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_7;

/**
 *
 * @author HP
 */
public class Problem_7 {

    public static void main(String[] args) {
        RegularOrder r = new RegularOrder("#1AA", "Raju", 200, 2, 10);
        r.displayInfo();
        System.out.println();
        
        ExpressOrder e = new ExpressOrder("#2BAA", "Tina", 300, 4, 20);
        e.displayInfo();
        System.out.println();
        
        PremiumOrder p = new PremiumOrder("#3PBAA", "Mina", 1300, 3, 10);
        p.displayInfo();
        System.out.println();
    }
}
