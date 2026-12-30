/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_1_theo;

/**
 *
 * @author HP
 */
public class Problem_1_Theo {

    public static void main(String[] args) {
        Test1 t1 = new Test1();
        t1.add();
        
        //System.out.println(t1.a); *a* can not be accessed because of *private*
        
        System.out.println(t1.x);
        
        System.out.println(t1.d); // will give the same result
        System.out.println(t1.value());  // will give the same result
    }
}
