/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exam_2024.Question1;

/**
 *
 * @author lab_services_student
 */
public class Movie {
     public static void main(String[] args) {
        // Movie names
        String[] movies = {"Napoleon", "Oppenheimer"};

        // Months
        String[] months = {"JAN", "FEB", "MAR"};

        // 2D array for ticket sales
        int[][] ticketSales = {
            {3000, 1500, 1700}, // Napoleon
            {3500, 1200, 1600}  // Oppenheimer
        };

        // Calculate totals
        int[] totalSales = new int[movies.length];
        for (int i = 0; i < movies.length; i++) {
            for (int j = 0; j < months.length; j++) {
                totalSales[i] += ticketSales[i][j];
            }
        }

        // Determine top performing movie
        String topMovie = "";
        int highestSales = 0;
        for (int i = 0; i < movies.length; i++) {
            if (totalSales[i] > highestSales) {
                highestSales = totalSales[i];
                topMovie = movies[i];
            }
        }

        // Display report
        System.out.println("MOVIE TICKET SALES REPORT - 2024\n");
        System.out.printf("%-12s%-8s%-8s%-8s\n", "", "JAN", "FEB", "MAR");
        System.out.println("---------------------------------------------------");

        for (int i = 0; i < movies.length; i++) {
            System.out.printf("%-12s", movies[i]);
            for (int j = 0; j < months.length; j++) {
                System.out.printf("%-8d", ticketSales[i][j]);
            }
            System.out.println();
        }

        System.out.println();
        for (int i = 0; i < movies.length; i++) {
            System.out.println("Total movie ticket sales for " + movies[i] + " = " + totalSales[i]);
        }

        System.out.println("\nTop performing movie: " + topMovie);
    }
}

