/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_4;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_4 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("Enter withdraw amount: ");
        double withdraw = input.nextDouble();
        
        ATMCashWithdrawal c = new ATMCashWithdrawal(10000, withdraw);
        
        c.withdraw();
    }
}
