/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_8;

/**
 *
 * @author HP
 */
public class Problem_8 {

    public static void main(String[] args) {
        Car c = new Car("101", "Toyta", 3000, 200);
        c.displayDetails(2);
        System.out.println();
        
        Motorcycle m = new Motorcycle("102", "Bazaz", 800, 100);
        m.displayDetails(3);
        System.out.println();
        
        Van v = new Van("103", "Abc", 500, 100);
        v.displayDetails(4);
    }
}
