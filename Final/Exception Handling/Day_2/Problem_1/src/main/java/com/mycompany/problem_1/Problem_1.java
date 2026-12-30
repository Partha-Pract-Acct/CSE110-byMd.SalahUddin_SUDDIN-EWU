/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class Problem_1 {

    public static void main(String[] args) {
        BillingSystem b = new BillingSystem(500, 100000);
        
        try {
            b.cal();
        }
        catch(OverweightCargoException e1) {
            System.out.println(e1);
        }
        catch(ExceedsDistanceException e2) {
            System.out.println(e2);
        }
    }
}
