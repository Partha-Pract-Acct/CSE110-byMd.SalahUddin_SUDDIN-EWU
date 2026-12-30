/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_1;

/**
 *
 * @author HP
 */
public class P_1 {

    public static void main(String[] args) {
        Library l = new Library("Central Library");
        
        Library.BookIssue b = l.new BookIssue("java programming", 10, 14, 5);
        b.cal();
    }
}
