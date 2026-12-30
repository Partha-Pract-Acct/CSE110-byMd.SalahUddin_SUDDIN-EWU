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
        Mobile mobile1 = new Mobile();
        Mobile mobile2 = new Mobile();

        mobile1.setInfo("Samsung", "Galaxy S24", 85000);
        mobile2.setInfo("Apple", "iPhone 15", 100000);

        mobile1.display();
        System.out.println();
        mobile2.display();
    }
}
