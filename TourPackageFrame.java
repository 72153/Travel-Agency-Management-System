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
public class TourPackageFrame extends JFrame{
   private static final String FILE_NAME = "packages.txt";
    private static int idCounter = 501;

    private List<TourPackage> packageList = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField txtName, txtDest, txtDays, txtPrice, txtSeats;

    public TourPackageFrame() {
        setTitle("Tour Package Management");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

       
        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Package"));
        inputPanel.setBackground(new Color(240, 255, 245));

        txtName  = new JTextField();
        txtDest  = new JTextField();
        txtDays  = new JTextField();
        txtPrice = new JTextField();
        txtSeats = new JTextField();

        inputPanel.add(new JLabel("  Package Name:")); inputPanel.add(txtName);
        inputPanel.add(new JLabel("  Destination:"));  inputPanel.add(txtDest);
        inputPanel.add(new JLabel("  Days:"));         inputPanel.add(txtDays);
        inputPanel.add(new JLabel("  Price/Person:")); inputPanel.add(txtPrice);
        inputPanel.add(new JLabel("  Seats:"));        inputPanel.add(txtSeats);

        JButton btnAdd    = new JButton("Add Package");
        JButton btnDelete = new JButton("Deleted Selected");
        JButton btnClear  = new JButton("Clear");

        inputPanel.add(btnAdd);
        inputPanel.add(btnDelete);
        inputPanel.add(btnClear);

      
        String[] columns = {"ID", "Package Name", "Destination", "Duration", "Price/Person", "Seats"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(table);

        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        loadFromFile();

        
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    String name  = txtName.getText().trim();
                    String dest  = txtDest.getText().trim();
                    int days     = Integer.parseInt(txtDays.getText().trim());
                    double price = Double.parseDouble(txtPrice.getText().trim());
                    int seats    = Integer.parseInt(txtSeats.getText().trim());

                    if (name.isEmpty() || dest.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    String id = "P" + idCounter++;
                    TourPackage pkg = new TourPackage(id, name, dest, days, price, seats);
                    packageList.add(pkg);
                    tableModel.addRow(pkg.toTableRow());
                    FileHelper.appendToFile(FILE_NAME, pkg.toFileString());
                    clearFields();
                    JOptionPane.showMessageDialog(null, "Package added! ID: " + id, "Success", JOptionPane.INFORMATION_MESSAGE);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Days, Price and Seats must be numbers!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) { JOptionPane.showMessageDialog(null, "Select a package first."); return; }
                int confirm = JOptionPane.showConfirmDialog(null, "Delete this package?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    String id = (String) tableModel.getValueAt(row, 0);
                    packageList.removeIf(p -> p.getPackageId().equals(id));
                    tableModel.removeRow(row);
                    saveAllToFile();
                }
            }
        });

        btnClear.addActionListener(e -> clearFields());

        setVisible(true);
    }

    private void clearFields() {
        txtName.setText(""); txtDest.setText(""); txtDays.setText("");
        txtPrice.setText(""); txtSeats.setText("");
    }

    private void loadFromFile() {
        for (String line : FileHelper.readFile(FILE_NAME)) {
            TourPackage p = TourPackage.fromFileString(line);
            if (p != null) {
                packageList.add(p);
                tableModel.addRow(p.toTableRow());
                try {
                    int num = Integer.parseInt(p.getPackageId().substring(1));
                    if (num >= idCounter) idCounter = num + 1;
                } catch (Exception ex) {}
            }
        }
    }

    private void saveAllToFile() {
        List<String> lines = new ArrayList<>();
        for (TourPackage p : packageList) lines.add(p.toFileString());
        FileHelper.writeFile(FILE_NAME, lines);
    }
}