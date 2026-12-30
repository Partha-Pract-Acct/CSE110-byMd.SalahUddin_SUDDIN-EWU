/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.stringshorting;

import java.util.Arrays;
import java.util.Collections;

/**
 *
 * @author HP
 */
public class StringShorting {

    public static void main(String[] args) {
        String[] names = {"Sana", "Naz", "Lara", "Hama", "Shara"};

        // Sort in ascending order
        Arrays.sort(names);

        System.out.println("Ascending order:");
        for (String s : names) {
            System.out.println(s);
        }

        System.out.println("********************");

        // Sort in descending order
        Arrays.sort(names, Collections.reverseOrder());

        System.out.println("Descending order:");
        for (String s : names) {
            System.out.println(s);
        }
    }
}
