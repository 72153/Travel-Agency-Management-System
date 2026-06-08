/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelagencymanagementsystem;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author HP
 */
public class PaymentFrame extends JFrame {
 
    private static final String FILE_NAME     = "payments.txt";
    private static final String BOOKING_FILE  = "bookings.txt";
    private static int idCounter = 7001;

    private DefaultTableModel tableModel;
    private JTable table;
    private JTextField txtBookingId;
    private JComboBox<String> cmbMethod;

    public PaymentFrame() {
        setTitle("Payment Management");
        setSize(850, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

       
        JPanel inputPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 15));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Process Payment"));
        inputPanel.setBackground(new Color(248, 240, 255));

        txtBookingId = new JTextField(10);
        cmbMethod    = new JComboBox<>(new String[]{"Cash", "Card", "Bank Transfer", "Online"});

        JButton btnPay    = new JButton("Pay Now");
        JButton btnRefund = new JButton("Refund");
        JButton btnView   = new JButton("View All Payments");

        inputPanel.add(new JLabel("Booking ID:"));
        inputPanel.add(txtBookingId);
        inputPanel.add(new JLabel("Payment Method:"));
        inputPanel.add(cmbMethod);
        inputPanel.add(btnPay);
        inputPanel.add(btnRefund);
        inputPanel.add(btnView);

        
        JLabel infoLabel = new JLabel("   Note: Enter the Booking ID to process its payment.");
        infoLabel.setForeground(Color.GRAY);
        infoLabel.setFont(new Font("Arial", Font.ITALIC, 12));

        
        String[] columns = {"Payment ID", "Booking ID", "Amount", "Method", "Status", "Date"};
        tableModel = new DefaultTableModel(columns, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setRowHeight(25);
        JScrollPane scroll = new JScrollPane(table);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.NORTH);
        topPanel.add(infoLabel, BorderLayout.SOUTH);

        setLayout(new BorderLayout(10, 10));
        add(topPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        loadFromFile();

        

      
        btnPay.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String bookingId = txtBookingId.getText().trim();
                if (bookingId.isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Enter a Booking ID!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

               
                double amount = getBookingAmount(bookingId);
                if (amount == -1) {
                    JOptionPane.showMessageDialog(null, "Booking ID not found!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

               
                if (isAlreadyPaid(bookingId)) {
                    JOptionPane.showMessageDialog(null, "Payment already done for this booking!");
                    return;
                }

                String method = (String) cmbMethod.getSelectedItem();
                String payId  = "PAY" + idCounter++;
                String date   = LocalDate.now().toString();

               
                tableModel.addRow(new String[]{ payId, bookingId, "Rs. " + amount, method, "Paid", date });

              
                FileHelper.appendToFile(FILE_NAME, payId + "," + bookingId + "," + amount + "," + method + ",Paid," + date);

                txtBookingId.setText("");
                JOptionPane.showMessageDialog(null,
                    "Payment Successful!\nPayment ID: " + payId + "\nAmount: Rs. " + amount,
                    "Payment Done", JOptionPane.INFORMATION_MESSAGE);
            }
        });

     
        btnRefund.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                int row = table.getSelectedRow();
                if (row == -1) { JOptionPane.showMessageDialog(null, "Select a payment row first."); return; }

                String status = (String) tableModel.getValueAt(row, 4);
                if (!status.equals("Paid")) {
                    JOptionPane.showMessageDialog(null, "Only 'Paid' payments can be refunded.");
                    return;
                }

                int confirm = JOptionPane.showConfirmDialog(null, "Process refund for this payment?", "Confirm", JOptionPane.YES_NO_OPTION);
                if (confirm == JOptionPane.YES_OPTION) {
                    tableModel.setValueAt("Refunded", row, 4);
                    saveAllToFile();
                    JOptionPane.showMessageDialog(null, "Refund processed!");
                }
            }
        });

        
        btnView.addActionListener(e -> JOptionPane.showMessageDialog(null,
            "Total payments shown in table: " + tableModel.getRowCount(), "Info", JOptionPane.INFORMATION_MESSAGE));

        setVisible(true);
    }

    
    private double getBookingAmount(String bookingId) {
        for (String line : FileHelper.readFile(BOOKING_FILE)) {
            Booking b = Booking.fromFileString(line);
            if (b != null && b.getBookingId().equals(bookingId)) {
                return b.getTotalAmount();
            }
        }
        return -1;
    }

    
    private boolean isAlreadyPaid(String bookingId) {
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            if (tableModel.getValueAt(i, 1).equals(bookingId) &&
                tableModel.getValueAt(i, 4).equals("Paid")) {
                return true;
            }
        }
        return false;
    }

    private void loadFromFile() {
        for (String line : FileHelper.readFile(FILE_NAME)) {
            String[] p = line.split(",");
            if (p.length >= 6) {
                tableModel.addRow(new String[]{ p[0], p[1], "Rs. " + p[2], p[3], p[4], p[5] });
                try {
                    int num = Integer.parseInt(p[0].substring(3));
                    if (num >= idCounter) idCounter = num + 1;
                } catch (Exception ex) {}
            }
        }
    }

    private void saveAllToFile() {
        List<String> lines = new ArrayList<>();
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String amount = ((String) tableModel.getValueAt(i, 2)).replace("Rs. ", "");
            lines.add(tableModel.getValueAt(i, 0) + "," +
                      tableModel.getValueAt(i, 1) + "," +
                      amount + "," +
                      tableModel.getValueAt(i, 3) + "," +
                      tableModel.getValueAt(i, 4) + "," +
                      tableModel.getValueAt(i, 5));
        }
        FileHelper.writeFile(FILE_NAME, lines);
    }
}