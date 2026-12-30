/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.p_4;

/**
 *
 * @author HP
 */
public class P_4 {

    public static void main(String[] args) {
        Employee e = new Employee("E101");
        
        Employee.Salary s = e.new Salary(40000, 5000, 3000);
        System.out.println("Employee ID: " + e.id);
        System.out.println("Basic Salary: " + s.basic);
        System.out.println("Bonus: " + s.bonus);
        System.out.println("Tax: " + s.tax);
        System.out.println("Net Salary: " + s.cal());
    }
}
