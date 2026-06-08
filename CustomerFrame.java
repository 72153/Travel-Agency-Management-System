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
public class CustomerFrame extends JFrame{
   
    
    private static final String FILE_NAME = "customers.txt";

    private static int idCounter = 1001;

    private List<Customer> customerList = new ArrayList<>();

    
    private DefaultTableModel tableModel;
    private JTable table;

    // Input fields
    private JTextField txtName, txtEmail, txtPhone, txtPassport, txtSearch;

    public CustomerFrame() {
        setTitle("Customer Management");
        setSize(800, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // close only this window

        // ── Top panel: input fields ───────────────────────────────────
        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Customer"));
        inputPanel.setBackground(new Color(240, 248, 255));

        txtName     = new JTextField(); txtName.setToolTipText("Full Name");
        txtEmail    = new JTextField(); txtEmail.setToolTipText("Email");
        txtPhone    = new JTextField(); txtPhone.setToolTipText("Phone");
        txtPassport = new JTextField(); txtPassport.setToolTipText("Passport No");

        inputPanel.add(new JLabel("  Name:")); inputPanel.add(txtName);
        inputPanel.add(new JLabel("  Email:")); inputPanel.add(txtEmail);
        inputPanel.add(new JLabel("  Phone:")); inputPanel.add(txtPhone);
        inputPanel.add(new JLabel("  Passport No:")); inputPanel.add(txtPassport);

        // ── Buttons ───────────────────────────────────────────────────
        JButton btnAdd    = new JButton("Add Customer");
        JButton btnDelete = new JButton("Deleted Selected");
        JButton btnClear  = new JButton("Clear Fields");
        JButton btnSearch = new JButton("Search");
        txtSearch         = new JTextField(15);

        inputPanel.add(btnAdd);
        inputPanel.add(btnDelete);
        inputPanel.add(btnClear);
        inputPanel.add(new JLabel("  Search by Name:"));
        inputPanel.add(txtSearch);
        inputPanel.add(btnSearch);
        
        String[] columns = {"ID", "Name", "Email", "Phone", "Passport No"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int row, int col) { return false; } 
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        table.setSelectionBackground(new Color(52, 152, 219));
        table.setSelectionForeground(Color.WHITE);
        JScrollPane scrollPane = new JScrollPane(table);

       
        setLayout(new BorderLayout(10, 10));
        add(inputPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        loadFromFile();

        

       
        btnAdd.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name     = txtName.getText().trim();
                String email    = txtEmail.getText().trim();
                String phone    = txtPhone.getText().trim();
                String passport = txtPassport.getText().trim();

               
                if (name.isEmpty() || email.isEmpty() || phone.isEmpty() || passport.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                
                String id = "C" + idCounter++;
                Customer c = new Customer(id, name, email, phone, passport);
                customerList.add(c);

                
                tableModel.addRow(c.toTableRow());

                
                FileHelper.appendToFile(FILE_NAME, c.toFileString());

                
                clearFields();
                JOptionPane.showMessageDialog(null, "Customer added! ID: " + id, "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

       
        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int selectedRow = table.getSelectedRow();
                if (selectedRow == -1) {
                    JOptionPane.showMessageDialog(null, "Please select a customer to delete.", "Warning", JOptionPane.WARNING_MESSAGE);
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(null, "Delete this customer?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    String id = (String) tableModel.getValueAt(selectedRow, 0);
                    customerList.removeIf(c -> c.getCustomerId().equals(id));
                    tableModel.removeRow(selectedRow);
                    saveAllToFile(); 
                }
            }
        });

        
        btnClear.addActionListener(e -> clearFields());

        
        btnSearch.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String keyword = txtSearch.getText().trim().toLowerCase();
                tableModel.setRowCount(0); // clear table first

                for (Customer c : customerList) {
                    if (c.getName().toLowerCase().contains(keyword)) {
                        tableModel.addRow(c.toTableRow()); // show matching rows
                    }
                }

                if (keyword.isEmpty()) loadTableFromList(); // show all if search box empty
            }
        });

        setVisible(true);
    }

   
    private void clearFields() {
        txtName.setText("");
        txtEmail.setText("");
        txtPhone.setText("");
        txtPassport.setText("");
    }

    
    private void loadFromFile() {
        List<String> lines = FileHelper.readFile(FILE_NAME);
        for (String line : lines) {
            Customer c = Customer.fromFileString(line);
            if (c != null) {
                customerList.add(c);
                tableModel.addRow(c.toTableRow());
                
                try {
                    int num = Integer.parseInt(c.getCustomerId().substring(1));
                    if (num >= idCounter) idCounter = num + 1;
                } catch (Exception ex) {}
            }
        }
    }

    
    private void loadTableFromList() {
        tableModel.setRowCount(0);
        for (Customer c : customerList) {
            tableModel.addRow(c.toTableRow());
        }
    }


    private void saveAllToFile() {
        List<String> lines = new ArrayList<>();
        for (Customer c : customerList) {
            lines.add(c.toFileString());
        }
        FileHelper.writeFile(FILE_NAME, lines);
    }
}