/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_3;

/**
 *
 * @author HP
 */
public class P_3 {

    public static void main(String[] args) {
        Student s = new Student("Bob");
        
        Student.Course c = s.new Course("Java", 25, 55, 15);
        c.cal();
    }
}
