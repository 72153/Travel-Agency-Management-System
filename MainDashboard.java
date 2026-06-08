package com.mycompany.travelagencymanagementsystem;
import javax.swing.*;
import java.awt.*;

public class MainDashboard extends JFrame {
    public MainDashboard() {
        setTitle("Travel System");
        setSize(600, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridLayout(3, 2, 10, 10));

        JButton c   = new JButton("Customer");
        JButton pck = new JButton("Package");
        JButton b   = new JButton("Booking");
        JButton pay = new JButton("Payment");
        JButton e   = new JButton("Employee");

        p.add(c);   p.add(pck);
        p.add(b);   p.add(pay);
        p.add(e);                  

        add(p);

        c.addActionListener(e1 -> new CustomerFrame());
        pck.addActionListener(e1 -> new TourPackageFrame());
        b.addActionListener(e1 -> new BookingFrame());
        pay.addActionListener(e1 -> new PaymentFrame());
        e.addActionListener(e1 -> new EmployeeFrame());

        setVisible(true);
    }
}