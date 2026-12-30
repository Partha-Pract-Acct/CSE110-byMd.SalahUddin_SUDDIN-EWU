/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_10;

/**
 *
 * @author HP
 */
public class Problem_10 {

    public static void main(String[] args) {
        StandardRoom s = new StandardRoom("S1", "Tom", 2);
        s.display();
        System.out.println();
        
        DeluxeRoom d = new DeluxeRoom("D1", "Rick", 4, 500);
        d.display();
        System.out.println();
        
        SuiteRoom sr = new SuiteRoom ("SR1", "Bob", 3, 500, 200);
        sr.display();
    }
}
