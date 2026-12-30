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
        FullTimeEmployee f = new FullTimeEmployee("101", "Johan", 50000, 0.2);
        f.displayEmployeeDetails();
        System.out.println();
        
        PartTimeEmployee p = new PartTimeEmployee("102", "Alise", 120, 150); //partTime
        p.displayEmployeeDetails();
        System.out.println();
        
        Contractor c = new Contractor("103", "Bob", 30000, 25000);
        c.displayEmployeeDetails();
    }
}
