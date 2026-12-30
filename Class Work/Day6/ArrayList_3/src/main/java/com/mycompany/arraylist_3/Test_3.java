/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arraylist_3;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class Test_3 {
    ArrayList<String> name = new ArrayList<String>();
    
    void input() {
        name.add("Partha");
        name.add("Hasib");
        name.add("Shibli");
        
        int i = name.indexOf("Shibli");
        name.set(i, "X_Change");
        
        int j = name.indexOf("Partha");
        System.out.println(j);
        
        name.remove("Shibli");
    }
    
    void display() {
        for(String n:name) {
            System.out.println(n);
        }
    }
}
