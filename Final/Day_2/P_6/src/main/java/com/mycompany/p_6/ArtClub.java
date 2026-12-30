/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.p_6;

import java.io.File;
import java.io.FileWriter;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class ArtClub {
    void writeMember() {
        try {
            FileWriter f = new FileWriter("members.txt", true);
            
            f.write("Rina, Salman, Afsana");
            
            System.out.println("Members added successfully");
            f.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
    
    void readMember() {
        try {
            File f = new File("members.txt");
            Scanner s = new Scanner(f);
            
            while(s.hasNextLine()) {
                String data = s.nextLine();
                System.out.println(data);
            }
            s.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
