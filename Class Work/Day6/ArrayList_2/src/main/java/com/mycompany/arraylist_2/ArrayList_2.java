/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arraylist_2;

/**
 *
 * @author HP
 */
public class ArrayList_2 {

    public static void main(String[] args) {
        Test_2 t = new Test_2();
        
        // Add elements
        t.input();
        t.display();

        // add(index, value)
        t.addAtIndex();
        t.display();

        // indexOf(value)
        t.findIndex();

        // get(index)
        t.getElement();

        // set(index, value)
        t.replaceElement();
        t.display();

        // remove(index)
        t.removeElement();
        t.display();

        // size()
        t.showSize();

        // toString()
        t.showList();

        // clear()
        t.clearList();
        t.showList();
    }
}
