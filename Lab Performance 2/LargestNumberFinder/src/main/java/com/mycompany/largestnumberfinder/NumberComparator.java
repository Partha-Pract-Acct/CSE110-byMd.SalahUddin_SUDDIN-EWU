/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.largestnumberfinder;

/**
 *
 * @author HP
 */
public class NumberComparator {
    private int a;
    private int b;
    private int c;
    
    public NumberComparator(int a, int b, int c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }
    
    public int findLargest() {
        int largest;
        
        if (a >= b && a >= c)
            largest = a;
        else if (b >= a && b>=c)
            largest = b;
        else
            largest = c;
        return largest;
    }
}
