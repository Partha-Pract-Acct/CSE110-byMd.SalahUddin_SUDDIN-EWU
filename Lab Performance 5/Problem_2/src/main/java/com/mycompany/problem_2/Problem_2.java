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
        Teacher t = new Teacher("Teacher", "00.1", 4000, 10);
        t.displayInfo();
        
        System.out.println();
        
        AdministrativeStaff a = new AdministrativeStaff("admission", "00.2", 2000, 10);
        a.displayInfo();
        
        System.out.println();
        
        LabAssistant l = new LabAssistant("Lab", "00.3", 1000, 10);
        t.displayInfo();
    }
}
