/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelagencymanagementsystem;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author HP
 */
public class BookingFrame extends JFrame {
    
   
    private static final String FILE_NAME = "bookings.txt";
    private static final String PKG_FILE  = "packages.txt";
    private static int idCounter = 3001;

    private List<Booking> bookingList = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField txtCustomerId, txtPackageId, txtPersons, txtDate;

    public BookingFrame() {
        setTitle("Booking / Reservations");
        setSize(900, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

       
        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("New Booking"));
        inputPanel.setBackground(new Color(255, 248, 240));

        txtCustomerId = new JTextField();
        txtPackageId  = new JTextField();
        txtPersons    = new JTextField();
        txtDate       = new JTextField("YYYY-MM-DD");

        inputPanel.add(new JLabel("  Customer ID:")); inputPanel.add(txtCustomerId);
        inputPanel.add(new JLabel("  Package ID:")); inputPanel.add(txtPackageId);
        inputPanel.add(new JLabel("  No. of Persons:")); inputPanel.add(txtPersons);
        inputPanel.add(new JLabel("  Travel Date:")); inputPanel.add(txtDate);

        JButton btnBook   = new JButton("Confirm Booking");
        JButton btnCancel = new JButton("Cancel Booking");
        JButton btnClear  = new JButton("Clear");

        inputPanel.add(btnBook);
        inputPanel.add(btnCancel);
        inputPanel.add(btnClear);

       
        String[] columns = {"Booking ID", "Customer ID", "Package ID", "Persons", "Total (Rs)", "Date", "Status"};
        tableModel = new DefaultTableModel(columns, 0) 
        {
            public boolean isCellEditable(int r, int c) 
            { 
                return false; 
            }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(table);

        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        loadFromFile();

        btnBook.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String custId  = txtCustomerId.getText().trim();
                    String pkgId   = txtPackageId.getText().trim();
                    int persons    = Integer.parseInt(txtPersons.getText().trim());
                    String date    = txtDate.getText().trim();

                    if (custId.isEmpty() || pkgId.isEmpty() || date.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Check if package exists and has seats, then calculate price
                    double pricePerPerson = getPriceFromFile(pkgId);
                    if (pricePerPerson == -1) {
                        JOptionPane.showMessageDialog(null, "Package ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    double total = pricePerPerson * persons;
                    String id = "B" + idCounter++;
                    Booking b = new Booking(id, custId, pkgId, persons, total, date);
                    bookingList.add(b);
                    tableModel.addRow(b.toTableRow());
                    FileHelper.appendToFile(FILE_NAME, b.toFileString());
                    clearFields();
                    JOptionPane.showMessageDialog(null,
                        "Booking Confirmed!\nID: " + id + "\nTotal: Rs. " + total,
                        "Booking Success", JOptionPane.INFORMATION_MESSAGE);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Persons must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        
        btnCancel.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) { JOptionPane.showMessageDialog(null, "Select a booking first."); return; }

                String status = (String) tableModel.getValueAt(row, 6);
                if (status.equals("Cancelled")) {
                    JOptionPane.showMessageDialog(null, "Already cancelled!"); return;
                }

                int confirm = JOptionPane.showConfirmDialog(null, "Cancel this booking?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    String id = (String) tableModel.getValueAt(row, 0);
                    for (Booking b : bookingList) {
                        if (b.getBookingId().equals(id)) {
                            b.setStatus("Cancelled");
                        }
                    }
                    tableModel.setValueAt("Cancelled", row, 6);
                    saveAllToFile();
                    JOptionPane.showMessageDialog(null, "Booking cancelled.");
                }
            }
        });

        btnClear.addActionListener(e -> clearFields());

        setVisible(true);
    }

    
    private double getPriceFromFile(String pkgId) {
        List<String> lines = FileHelper.readFile(PKG_FILE);
        for (String line : lines) {
            TourPackage p = TourPackage.fromFileString(line);
            if (p != null && p.getPackageId().equals(pkgId)) {
                return p.getPricePerPerson();
            }
        }
        return -1; 
    }

    private void clearFields() {
        txtCustomerId.setText(""); 
        txtPackageId.setText("");
        txtPersons.setText(""); 
        txtDate.setText("YYYY-MM-DD");
    }

    private void loadFromFile() {
        for (String line : FileHelper.readFile(FILE_NAME)) {
            Booking b = Booking.fromFileString(line);
            if (b != null) {
                bookingList.add(b);
                tableModel.addRow(b.toTableRow());
                try {
                    int num = Integer.parseInt(b.getBookingId().substring(1));
                    if (num >= idCounter) idCounter = num + 1;
                } catch (Exception ex) {}
            }
        }
    }

    private void saveAllToFile() {
        List<String> lines = new ArrayList<>();
        for (Booking b : bookingList) lines.add(b.toFileString());
        FileHelper.writeFile(FILE_NAME, lines);
    }
}