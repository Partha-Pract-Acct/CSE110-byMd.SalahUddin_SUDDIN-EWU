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
        LibraryFine l = new LibraryFine(-200);
        try {
            l.addFile();
        }
        catch(NegativeFineException e) {
            System.out.println(e);
        }
    }
}
