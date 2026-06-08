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
public class EmployeeFrame extends JFrame {
    
    private static final String FILE_NAME = "employees.txt";
    private static int idCounter = 201;

    private List<Employee> empList = new ArrayList<>();
    private DefaultTableModel tableModel;
    private JTable table;

    private JTextField txtName, txtEmail, txtPhone, txtSalary;
    private JComboBox<String> cmbDesignation;

      public EmployeeFrame() {
        setTitle("Employee / Agent Management");
        setSize(850, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);


        
        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Add New Employee"));
        inputPanel.setBackground(new Color(255, 240, 240));

        txtName  = new JTextField();
        txtEmail = new JTextField();
        txtPhone = new JTextField();
        txtSalary= new JTextField();
        cmbDesignation = new JComboBox<>(new String[]{"Travel Agent", "Manager", "Accounts Staff", "Tour Guide"});

        inputPanel.add(new JLabel("  Name:"));        inputPanel.add(txtName);
        inputPanel.add(new JLabel("  Email:"));       inputPanel.add(txtEmail);
        inputPanel.add(new JLabel("  Phone:"));       inputPanel.add(txtPhone);
        inputPanel.add(new JLabel("  Designation:")); inputPanel.add(cmbDesignation);
        inputPanel.add(new JLabel("  Salary (Rs):")); inputPanel.add(txtSalary);

        JButton btnAdd    = new JButton("Add Employee");
        JButton btnDelete = new JButton("Deleted Selected");
        JButton btnClear  = new JButton("Clear");

        inputPanel.add(btnAdd);
        inputPanel.add(btnDelete);
        inputPanel.add(btnClear);

       
        String[] columns = {"ID", "Name", "Email", "Phone", "Designation", "Salary"};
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
                    String name   = txtName.getText().trim();
                    String email  = txtEmail.getText().trim();
                    String phone  = txtPhone.getText().trim();
                    String desig  = (String) cmbDesignation.getSelectedItem();
                    double salary = Double.parseDouble(txtSalary.getText().trim());

                    if (name.isEmpty() || email.isEmpty() || phone.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "Fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    String id = "E" + idCounter++;
                    Employee emp = new Employee(id, name, email, phone, desig, salary);
                    empList.add(emp);
                    tableModel.addRow(emp.toTableRow());
                    FileHelper.appendToFile(FILE_NAME, emp.toFileString());
                    clearFields();
                    JOptionPane.showMessageDialog(null, "Employee added! ID: " + id, "Success", JOptionPane.INFORMATION_MESSAGE);

                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(null, "Salary must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        btnDelete.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) { JOptionPane.showMessageDialog(null, "Select an employee first."); return; }
                int confirm = JOptionPane.showConfirmDialog(null, "Delete this employee?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    String id = (String) tableModel.getValueAt(row, 0);
                    empList.removeIf(emp -> emp.getEmployeeId().equals(id));
                    tableModel.removeRow(row);
                    saveAllToFile();
                }
            }
        });

        btnClear.addActionListener(e -> clearFields());

        setVisible(true);
    }

    private void clearFields() {
        txtName.setText(""); txtEmail.setText("");
        txtPhone.setText(""); txtSalary.setText("");
    }

    private void loadFromFile() {
        for (String line : FileHelper.readFile(FILE_NAME)) {
            Employee emp = Employee.fromFileString(line);
            if (emp != null) {
                empList.add(emp);
                tableModel.addRow(emp.toTableRow());
                try {
                    int num = Integer.parseInt(emp.getEmployeeId().substring(1));
                    if (num >= idCounter) idCounter = num + 1;
                } catch (Exception ex) {}
            }
        }
    }

    private void saveAllToFile() {
        List<String> lines = new ArrayList<>();
        for (Employee emp : empList) lines.add(emp.toFileString());
        FileHelper.writeFile(FILE_NAME, lines);
    }
}
