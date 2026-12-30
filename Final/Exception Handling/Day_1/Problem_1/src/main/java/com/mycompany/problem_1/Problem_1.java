/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_1;

/**
 *
 * @author HP
 */
public class Problem_1 {

    public static void main(String[] args) {
        VoterRegistration v = new VoterRegistration(4);
        
        try {
            v.checkAge();
        }
        catch(AgeException a) {
            System.out.println(a);
        }
    }
}
