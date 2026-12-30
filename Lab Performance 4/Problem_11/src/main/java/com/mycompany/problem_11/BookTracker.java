/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_11;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class BookTracker {
    int[] shelves = {1, 2, 3};
    ArrayList<String> books = new ArrayList<>();
    ArrayList<Integer> locations = new ArrayList<>();

    void addBook(String book, int shelf) {
        for (int s : shelves) {
            if (s == shelf) {
                books.add(book);
                locations.add(shelf);
                System.out.println("Book added!");
                return;
            }
        }

        System.out.println("Shelf not found!");
    }

    void removeBook(String book) {
        int index = books.indexOf(book);

        if (index != -1) {
            books.remove(index);
            locations.remove(index);
            System.out.println("Book removed!");
        } else {
            System.out.println("Book not found!");
        }
    }

    void searchBook(String book) {
        int index = books.indexOf(book);

        if (index != -1) {
            System.out.println("Book is on shelf " + locations.get(index));
        } else {
            System.out.println("Book not found!");
        }
    }
}
