/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.readfile;

import java.io.File;
import java.util.Scanner;

/**
 *
 * @author HP
 */
public class ReadFile {

    public static void main(String[] args) {
        try {
            File myObj = new File("read.txt");
            Scanner myRead = new Scanner(myObj);
            while(myRead.hasNextLine()) {
                String data = myRead.nextLine();
                System.out.println(data);
            }
            myRead.close();
        }
        catch(Exception e) {
            System.out.println(e);
        }
    }
}
