/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.largestnumberfinder;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class LargestNumberFinder {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Please enter first element: ");
        int a = input.nextInt();
        
        System.out.println("Please enter second element: ");
        int b = input.nextInt();
        
        System.out.println("Please enter third element: ");
        int c = input.nextInt();
        
        NumberComparator result = new NumberComparator(a, b, c);
        
        System.out.println("The largest number is: " + result.findLargest());
    }
}
