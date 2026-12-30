/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_3;

/**
 *
 * @author HP
 */
public class Problem_3 {

    public static void main(String[] args) {
        Electronics e = new Electronics("A.1", "Mouse", 1000, 10);
        e.displayProduct();
        System.out.println();
        
        Clothing c = new Clothing("B.1", "Panjabi", 4000, 25);
        c.displayProduct();
        System.out.println();
        
        Grocery g = new Grocery("C.1", "Rice", 400);
        g.displayProduct();
    }
}
