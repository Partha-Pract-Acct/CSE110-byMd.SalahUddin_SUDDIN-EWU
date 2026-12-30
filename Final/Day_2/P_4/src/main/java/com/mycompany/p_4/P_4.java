/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_4;

/**
 *
 * @author HP
 */
public class P_4 {

    public static void main(String[] args) {
        LibraryFine lib1 = new LibraryFine(7);
        
        try {
            lib1.addFine();
        }
        catch(FineException e) {
            System.out.println(e);
        }
        
        LibraryFine lib2 = new LibraryFine(-5);
        
        try {
            lib2.addFine();
        }
        catch(FineException e) {
            System.out.println(e);
        }
    }
}
