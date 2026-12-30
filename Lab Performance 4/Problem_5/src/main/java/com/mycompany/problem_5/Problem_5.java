/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.problem_5;

import java.util.Scanner;

/**
 *
 * @author HP
 */
public class Problem_5 {

    public static void main(String[] args) {
        Scanner s = new Scanner (System.in);
        ContactManager c = new ContactManager();
        
        int choice = 0;
        
        while(choice!=5) {
            System.out.println("\n1. Add Contact");
            System.out.println("2. Remove Contact");
            System.out.println("3. Search Contact");
            System.out.println("4. Display Contacts");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            
            choice = s.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name1 = s.next();
                    c.addContact(name1);
                    break;

                case 2:
                    System.out.print("Enter name to remove: ");
                    String name2 = s.next();
                    c.removeContact(name2);
                    break;

                case 3:
                    System.out.print("Enter name to search: ");
                    String name3 = s.next();
                    c.searchContact(name3);
                    break;

                case 4:
                    c.display();
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        s.close();
            
            /*if(choice == 1) {
                System.out.println("Enter name: ");
                String name = s.next();
                c.addContact(name);
            }
            else if(choice == 2) {
                System.out.print("Enter name to remove: ");
                String name = s.next();
                c.removeContact(name);
            }
            
            else if(choice == 3) {
                System.out.print("Enter name to search: ");
                String name = s.next();
                c.searchContact(name);
            }
            else if(choice == 4) {
                c.display();
            }
            else {
                System.out.println("Invalid choice!");
            }
        }*/
    }
}
