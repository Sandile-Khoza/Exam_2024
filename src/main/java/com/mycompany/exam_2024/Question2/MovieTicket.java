/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exam_2024.Question2;

/**
 *
 * @author lab_services_student
 */
public class MovieTicket implements IMovieTicket {
    private static final double VAT_RATE = 0.14; // 14%

    public double CalculateTotalTicketPrice(int numberOfTickets, double ticketPrice) {
        double totalExclVAT = numberOfTickets * ticketPrice;
        double vatAmount = totalExclVAT * VAT_RATE;
        return totalExclVAT + vatAmount;
    }

    public boolean ValidateData(MovieTicketsData data) {
        if (data.getMovieName() == null || data.getMovieName().trim().isEmpty()) {
            return false;
        }
        if (data.getTicketPrice() <= 0) {
            return false;
        }
        if (data.getNumberOfTickets() <= 0) {
            return false;
        }
        return true;
    }
}