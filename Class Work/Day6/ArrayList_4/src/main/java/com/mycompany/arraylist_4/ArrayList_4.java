/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arraylist_4;

/**
 *
 * @author HP
 */
public class ArrayList_4 {

    public static void main(String[] args) {
        Test_4 t = new Test_4();
        
        t.input();
        t.display();
        
        // Calling ArrayList methods through the object
        System.out.println(t.name.size());
        
        t.name.set(1, "X_change");
        t.display();
    }
}
