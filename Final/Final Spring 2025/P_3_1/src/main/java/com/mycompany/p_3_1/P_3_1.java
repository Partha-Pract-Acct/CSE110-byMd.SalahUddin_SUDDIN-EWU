/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_3_1;

/**
 *
 * @author HP
 */
public class P_3_1 {

    public static void main(String[] args) {
        Member m1 = new Member("Riya");
        Member m2 = new Member("Bob");
        
        m1.addname();
        m2.addname();
        
        m1.readData();
//        m2.readData(); // call only one to read in the console
    }
}
