/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_6;

/**
 *
 * @author HP
 */
public class Problem_6 {

    public static void main(String[] args) {
        TheoryCourse t = new TheoryCourse("MAT104", "Co-ordinate Geometry and Vector Analysis", 3, 2000);
        t.displayInfo();
        System.out.println();
        
        LabCourse l = new LabCourse("CSE110", " Object Oriented Programming", 4.5, 2000, 1200);
        l.displayInfo();
        System.out.println();
        
        ProjectCourse p = new ProjectCourse("100", "Xyz", 1);
        p.displayInfo();
    }
}
