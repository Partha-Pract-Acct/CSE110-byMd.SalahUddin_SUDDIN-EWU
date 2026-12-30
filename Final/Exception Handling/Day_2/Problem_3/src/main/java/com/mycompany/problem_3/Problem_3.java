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
        Courier c = new Courier(2224);
        
        try {
            c.calculation();
        }
        catch(OverWeightException ex) {
            System.out.println(ex);
        }
    }
}
