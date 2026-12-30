/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.arraylist_2;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class Test_2 {
    ArrayList<String> name = new ArrayList<>();

    void input() {
        name.add("Partha");
        name.add("Hasib");
        name.add("Shibli");
    }

    void addAtIndex() {
        name.add(1, "Rahim");
    }

    void findIndex() {
        System.out.println("Index of Hasib: "
                + name.indexOf("Hasib"));
    }

    void getElement() {
        System.out.println("Element at index 0: "
                + name.get(0));
    }

    void replaceElement() {
        int i = name.indexOf("Hasib");
        name.set(i, "Md Hasib");
    }

    void removeElement() {
        name.remove(0);
    }

    void showSize() {
        System.out.println("Size: " + name.size());
    }

    void showList() {
        System.out.println(name.toString());
    }

    void clearList() {
        name.clear();
    }

    void display() {
        for (String n : name) {
            System.out.println(n);
        }
    }
}
