/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exam_2024.Question2;

import javax.swing.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 *
 * @author lab_services_student
 */
public class MovieHandler implements ActionListener {
    private MovieTicketCalculator frame;
    private MovieTicket ticketLogic = new MovieTicket();

    public MovieHandler(MovieTicketCalculator frame) {
        this.frame = frame;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();

        // ===== EXIT =====
        if (source == frame.mnuExit) {
            System.exit(0);
        }

        // ===== PROCESS =====
        if (source == frame.mnuProcess) {
            try {
                String movieName = (String) frame.cmbMovie.getSelectedItem();
                int numTickets = Integer.parseInt(frame.txtTickets.getText());
                double ticketPrice = Double.parseDouble(frame.txtPrice.getText());

                MovieTicketsData data = new MovieTicketsData(movieName, numTickets, ticketPrice);

                // VALIDATION
                if (!ticketLogic.ValidateData(data)) {
                    JOptionPane.showMessageDialog(frame,
                            "Invalid input!\nEnsure all fields are filled correctly:\n" +
                                    "- Movie name not empty\n- Price > 0\n- Tickets > 0",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                double totalInclVAT = ticketLogic.CalculateTotalTicketPrice(numTickets, ticketPrice);

                String report = "MOVIE NAME: " + movieName +
                        "\nTICKET PRICE: R " + ticketPrice +
                        "\nNUMBER OF TICKETS: " + numTickets +
                        "\nTOTAL PRICE (incl. VAT): R " + String.format("%.2f", totalInclVAT);

                frame.txtReport.setText(report);

                // SAVE TO FILE
                saveReportToFile(report);
                JOptionPane.showMessageDialog(frame, "Report saved successfully!", "Saved", JOptionPane.INFORMATION_MESSAGE);

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(frame,
                        "Please enter valid numeric values for tickets and price!",
                        "Input Error", JOptionPane.ERROR_MESSAGE);
            } catch (IOException ex) {
                JOptionPane.showMessageDialog(frame, "Error saving file: " + ex.getMessage(),
                        "File Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // ===== CLEAR =====
        if (source == frame.mnuClear) {
            frame.cmbMovie.setSelectedIndex(0);
            frame.txtTickets.setText("");
            frame.txtPrice.setText("");
            frame.txtReport.setText("");
        }
    }

    private void saveReportToFile(String report) throws IOException {
        FileWriter writer = new FileWriter("report.txt", true);
        writer.write(report + "\n--------------------------------------\n");
        writer.close();
    }
}