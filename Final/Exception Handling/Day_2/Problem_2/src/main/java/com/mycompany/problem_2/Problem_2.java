/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_2;

/**
 *
 * @author HP
 */
public class Problem_2 {

    public static void main(String[] args) {
        BillingSystem b = new BillingSystem(4, 7, 44, 9);
        
        try {
            System.out.println("Total bill: " + b.cal());
        }
        catch(QuantityException e) {
            System.out.println(e);
        }
    }
}
