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
        SavingsAccount s = new SavingsAccount("1002.012", "Partha", 0, 5);
        s.deposit(3000);
        s.calculateRate();
        s.displayAccountInfo();
        
        System.out.println();
        
        CurrentAccount c = new CurrentAccount("3000.25", "Abc", 0, 4000);
        c.deposit(10000);
        c.withdraw(400);
        c.displayAccountInfo();
    }
}
