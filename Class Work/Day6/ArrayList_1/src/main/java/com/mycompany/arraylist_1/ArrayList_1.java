/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.arraylist_1;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class ArrayList_1 {

    public static void main(String[] args) {
        ArrayList<String> name = new ArrayList<>();

        // 1. add(value)
        name.add("Partha");
        name.add("Hasib");
        name.add("Shibli");
        System.out.println("Original List: " + name);

        // 2. add(index, value)
        name.add(1, "Rahim");
        System.out.println("After add(index, value): " + name);

        // 3. indexOf(value)
        int i = name.indexOf("Hasib");
        System.out.println("Index of Hasib: " + i);

        // 4. get(index)
        System.out.println("Element at index 2: " + name.get(2));

        // 5. set(index, value)
        name.set(i, "Md Hasib");
        System.out.println("After set(): " + name);

        // 6. remove(index)
        name.remove(1);
        System.out.println("After remove(): " + name);

        // 7. size()
        System.out.println("List size: " + name.size());

        // 8. toString()
        System.out.println("List as String: " + name.toString());

        // 9. clear()
        name.clear();
        System.out.println("After clear(): " + name);
    }
}
