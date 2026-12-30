/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_2;

/**
 *
 * @author HP
 */
public class P_2 {

    public static void main(String[] args) {
        LibraryFine l = new LibraryFine(-100);
        
        try {
            l.addFine();
        }
        catch(FineException e) {
            System.out.println(e);
        }
    }
}
