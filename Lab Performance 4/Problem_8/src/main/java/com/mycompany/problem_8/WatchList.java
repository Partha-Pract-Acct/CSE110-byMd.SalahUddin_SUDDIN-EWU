/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.problem_8;

import java.util.ArrayList;

/**
 *
 * @author HP
 */
public class WatchList {
    ArrayList<String> movie = new ArrayList<String>();
    
    public void addMovie(String name) {
        movie.add(name);
        System.out.println("Movie added successfully");
    }
    
    public void movieWatched(String name) {
        if(movie.remove(name))
            System.out.println("Movie marked as watched");
        else
            System.out.println("Movie not found");
    }
    
    public void remainingMovie() {
        for(String movie:movie)
                System.out.println(movie);
    }
    
    public void totalMoviesLeft() {
        System.out.println("Total movie left: " + movie);
    }
}
