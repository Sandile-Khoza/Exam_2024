/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exam_2024.Question1;

/**
 *
 * @author lab_services_student
 */
public class MovieTickets implements IMovieTickets {

    // Calculates the total movie sales for a given movie
    @Override
    public int TotalMovieSales(int[] movieTicketSales) {
        int total = 0;
        for (int sale : movieTicketSales) {
            total += sale;
        }
        return total;
    }

    // Determines which movie has the highest total sales
    @Override
    public String TopMovie(String[] movies, int[] totalSales) {
        int max = totalSales[0];
        String topMovie = movies[0];

        for (int i = 1; i < totalSales.length; i++) {
            if (totalSales[i] > max) {
                max = totalSales[i];
                topMovie = movies[i];
            }
        }
        return topMovie;
    }
}

