/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelagencymanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
/**
 *
 * @author HP
 */
public class Dashboard extends JFrame {

    private final JLabel titleLabel;
    private final JPanel mainPanel;

    public Dashboard() {
        setTitle("Travel Agency Management System - Dashboard");
        setSize(800, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        mainPanel = new JPanel();
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(240, 248, 255));

        titleLabel = new JLabel("TRAVEL AGENCY DASHBOARD");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBounds(220, 30, 400, 40);
        mainPanel.add(titleLabel);

        JButton customerBtn = new JButton("Customer");
        JButton packageBtn = new JButton("Tour Packages");
        JButton bookingBtn = new JButton("Booking");
        JButton paymentBtn = new JButton("Payment");
        JButton logoutBtn = new JButton("Logout");

        customerBtn.setBounds(300, 100, 200, 40);
        packageBtn.setBounds(300, 160, 200, 40);
        bookingBtn.setBounds(300, 220, 200, 40);
        paymentBtn.setBounds(300, 280, 200, 40);
        logoutBtn.setBounds(300, 340, 200, 40);

        mainPanel.add(customerBtn);
        mainPanel.add(packageBtn);
        mainPanel.add(bookingBtn);
        mainPanel.add(paymentBtn);
        mainPanel.add(logoutBtn);

       
        customerBtn.addActionListener((ActionEvent e) -> {
            new CustomerFrame().setVisible(true);
        });

       
        bookingBtn.addActionListener((ActionEvent e) -> {
            new BookingFrame().setVisible(true);
        });


        logoutBtn.addActionListener((ActionEvent e) -> {
            dispose();
            new Login().setVisible(true);
        });

        add(mainPanel);
    }
}
