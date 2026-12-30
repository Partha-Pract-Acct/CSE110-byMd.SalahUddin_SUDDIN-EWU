/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_5;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class ContactManager {
    ArrayList<String> contacts = new ArrayList<String>();
    
    public void addContact(String name) {
        contacts.add(name);
        System.out.println("Contract added!");
    }
    
    public void removeContact(String name) {
        if(contacts.remove(name))
            System.out.println("Contact removed!");
        else
            System.out.println("Contract not found!");
    }
    
    public void searchContact(String name) {
        if(contacts.contains(name))
            System.out.println("Contact found: " + name);
        else
            System.out.println("Contact not found!");
    }
    
    public void display() {
        for(String name:contacts) {
            System.out.println(name);
        }
    }
}
