/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_3_1;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Member {
    String name;
    Member(String name) {
        this.name = name;
    }
    
    void addname() {
        try {
            FileWriter f = new FileWriter("member.txt", true);
            f.write(name + "\n");
            f.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
    
    void readData() {
        try {
            File f = new File("member.txt");
            Scanner s = new Scanner(f);
            
            while(s.hasNextLine()) {
                System.out.println(s.nextLine());
            }
            s.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
