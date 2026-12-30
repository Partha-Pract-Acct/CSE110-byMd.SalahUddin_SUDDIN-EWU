/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_4;

/**
 *
 * @author HP
 */
public class Problem_4 {

    public static void main(String[] args) {
        InPatient i = new InPatient("A.1", "Abc", 22, 500, 4000, 800);
        i.displayPatient();
        System.out.println();
        
        OutPatient o = new OutPatient("B.1", "Def", 20, 500, 10000);
        o.displayPatient();
        System.out.println();
        
        EmergencyPatient e = new EmergencyPatient("C.1", "Ghi", 32, 500, 100);
        e.displayPatient();
    }
}
