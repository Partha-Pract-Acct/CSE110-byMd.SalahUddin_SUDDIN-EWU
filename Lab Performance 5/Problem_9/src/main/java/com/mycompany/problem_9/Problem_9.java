/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_9;

/**
 *
 * @author HP
 */
public class Problem_9 {

    public static void main(String[] args) {
        StudentPackage s = new StudentPackage("S1", 400, 30, 180, 10);
        s.displayBill();
        System.out.println();
        
        BusinessPackage b = new BusinessPackage("B1", 600, 30, 240, 15);
        b.displayBill();
        System.out.println();
        
        PremiumPackage p = new PremiumPackage("P1", 1900, 100);
        p.displayBill();
    }
}
