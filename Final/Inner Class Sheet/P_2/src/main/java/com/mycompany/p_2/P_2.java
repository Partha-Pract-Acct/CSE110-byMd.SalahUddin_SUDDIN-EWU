/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_2;

/**
 *
 * @author HP
 */
public class P_2 {

    public static void main(String[] args) {
        BankAccount b = new BankAccount(12345);
        
        BankAccount.Transaction t = b.new Transaction(5000, 1800);
        t.cal();
    }
}
