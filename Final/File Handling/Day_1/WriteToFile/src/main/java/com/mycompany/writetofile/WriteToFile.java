/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.writetofile;

import java.io.FileWriter;

/**
 *
 * @author HP
 */
public class WriteToFile {

    public static void main(String[] args) {
        try {
            FileWriter myWrite = new FileWriter("filename.txt");
            myWrite.write("Hello!\n");
            myWrite.write("Files in java might be tricky, but it is fun enough!");
            myWrite.close();
            System.out.println("File Write successfully!");
        }
        catch(Exception e) {
            System.out.println("An errror occured");
        }
    }
}
