/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_5;

/**
 *
 * @author HP
 */
public class Problem_5 {

    public static void main(String[] args) {
        Car c = new Car("AB123", "Rahim", 50, 4);
        c.displayBill();
        System.out.println();
        
        Bike b = new Bike("Bike122", "Tom", 50, 10);
        b.displayBill();
        System.out.println();
        
        PremiumCar pc = new PremiumCar("prCar00", "jerry", 50, 6);
        pc.displayBill();
    }
}
