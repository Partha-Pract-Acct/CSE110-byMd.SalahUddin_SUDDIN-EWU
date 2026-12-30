/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arraylist_2_1;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class Test_2_1 {
    ArrayList<String> name = new ArrayList<>();

    void input() {
        name.add("Partha");
        name.add("Hasib");
        name.add("Shibli");

        System.out.println("1. After adding names:");
        display();
        System.out.println();
    }
    
    void display() {
        for (String n : name) {
            System.out.println(n);
        }
    }

    void addAtIndex() {
        name.add(1, "Rahim");

        System.out.println("2. After add(index, value):");
        display();
        System.out.println();
    }

    void findIndex() {
        System.out.println("3. Using indexOf():");
        System.out.println("Index of Hasib: " + name.indexOf("Hasib"));
        System.out.println();
    }

    void getElement() {
        System.out.println("4. Using get():");
        System.out.println("Element at index 0: " + name.get(0));
        System.out.println();
    }

    void replaceElement() {
        int i = name.indexOf("Hasib");
        name.set(i, "Md Hasib");

        System.out.println("5. After set(index, value):");
        display();
        System.out.println();
    }

    void removeElement() {
        name.remove(0);

        System.out.println("6. After remove(index):");
        display();
        System.out.println();
    }

    void showSize() {
        System.out.println("7. Using size():");
        System.out.println("Size: " + name.size());
        System.out.println();
    }

    void showList() {
        System.out.println("8. Using toString():");
        System.out.println(name.toString());
        System.out.println();
    }

    void clearList() {
        name.clear();

        System.out.println("9. After clear():");
        System.out.println(name);
        System.out.println();
    }
}
