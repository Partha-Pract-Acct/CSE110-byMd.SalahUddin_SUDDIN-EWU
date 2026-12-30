/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_3;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Member {
    void addName(String name) {
        try {
            FileWriter f = new FileWriter("member.txt", true);
            
            f.write(name + "\n");
            System.out.println("Successful!");
            f.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
    
    void readName() {
        try {
            File f = new File("member.txt");
            Scanner s = new Scanner(f);
            
            while(s.hasNextLine()) {
                String data = s.nextLine();
                System.out.println(data);
            }
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
