/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exam_2024.Question2;

/**
 *
 * @author lab_services_student
 */
import javax.swing.*;

public class MovieTicketCalculator extends JFrame {
    JLabel lblMovie, lblTickets, lblPrice, lblReport;
    JComboBox<String> cmbMovie;
    JTextField txtTickets, txtPrice;
    JTextArea txtReport;
    JMenuBar menuBar;
    JMenu menuFile, menuTools;
    JMenuItem mnuExit, mnuProcess, mnuClear;
    MovieHandler handler;

    public MovieTicketCalculator() {
        setTitle("Movie Ticket System");
        setSize(450, 400);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // ===== MENU BAR =====
        menuBar = new JMenuBar();
        menuFile = new JMenu("File");
        menuTools = new JMenu("Tools");

        mnuExit = new JMenuItem("Exit");
        mnuProcess = new JMenuItem("Process");
        mnuClear = new JMenuItem("Clear");

        menuFile.add(mnuExit);
        menuTools.add(mnuProcess);
        menuTools.add(mnuClear);
        menuBar.add(menuFile);
        menuBar.add(menuTools);
        setJMenuBar(menuBar);

        // ===== LABELS =====
        lblMovie = new JLabel("Movie:");
        lblMovie.setBounds(50, 30, 150, 25);
        add(lblMovie);

        lblTickets = new JLabel("Number of Tickets:");
        lblTickets.setBounds(50, 70, 150, 25);
        add(lblTickets);

        lblPrice = new JLabel("Ticket Price:");
        lblPrice.setBounds(50, 110, 150, 25);
        add(lblPrice);

        lblReport = new JLabel("Ticket Report:");
        lblReport.setBounds(50, 190, 150, 25);
        add(lblReport);

        // ===== INPUT FIELDS =====
        String[] movies = {"Napoleon", "Oppenheimer", "Damsel"};
        cmbMovie = new JComboBox<>(movies);
        cmbMovie.setBounds(200, 30, 150, 25);
        add(cmbMovie);

        txtTickets = new JTextField();
        txtTickets.setBounds(200, 70, 150, 25);
        add(txtTickets);

        txtPrice = new JTextField();
        txtPrice.setBounds(200, 110, 150, 25);
        add(txtPrice);

        // ===== TEXT AREA =====
        txtReport = new JTextArea();
        txtReport.setBounds(50, 220, 320, 100);
        txtReport.setEditable(false);
        add(txtReport);

        // ===== HANDLER =====
        handler = new MovieHandler(this);
        mnuExit.addActionListener(handler);
        mnuProcess.addActionListener(handler);
        mnuClear.addActionListener(handler);
    }
}