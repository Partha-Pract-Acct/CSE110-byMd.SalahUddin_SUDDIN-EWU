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
        BankAccount b = new BankAccount(100, 500);
        
        try {
            b.withdrawMoney();
        }
        catch(BankAccountException e) {
            System.out.println(e);
        }
        finally {
            System.out.println("Thank you");
        }
    }
}
