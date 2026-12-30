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
        FoodCorner food1 = new FoodCorner("Coca-Cola", "Beverage", 150);
        FoodCorner food2 = new FoodCorner("Barger", "Fastfood", 600);
        
        food1.display();
        System.out.println();
        food2.display();
    }
}
