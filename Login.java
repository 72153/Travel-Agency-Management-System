/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelagencymanagementsystem;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
/**
 *
 * @author HP
 */

public class Login extends JFrame implements ActionListener {

    
    JLabel titleLabel;
    JLabel userLabel;
    JLabel passLabel;

   
    JTextField userField;
    JPasswordField passField;

   
    JButton loginBtn;
    JButton resetBtn;
    JButton exitBtn;

    
    Login() {

        
        setTitle("Travel Agency Management System");

       
        setSize(500, 400);

        
        setLayout(null);

        
        setLocationRelativeTo(null);

        
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

      
        getContentPane().setBackground(new Color(240, 248, 255));

       
        titleLabel = new JLabel("Travel Agency Login");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(Color.BLUE);
        titleLabel.setBounds(120, 30, 300, 40);
        add(titleLabel);

       
        userLabel = new JLabel("Username:");
        userLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        userLabel.setBounds(60, 110, 120, 30);
        add(userLabel);

        userField = new JTextField();
        userField.setBounds(180, 110, 200, 30);
        userField.setFont(new Font("Arial", Font.PLAIN, 16));
        add(userField);

       
        passLabel = new JLabel("Password:");
        passLabel.setFont(new Font("Arial", Font.PLAIN, 18));
        passLabel.setBounds(60, 170, 120, 30);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(180, 170, 200, 30);
        passField.setFont(new Font("Arial", Font.PLAIN, 16));
        add(passField);

        
        loginBtn = new JButton("Login");
        loginBtn.setBounds(50, 270, 110, 40);
        loginBtn.setBackground(Color.BLUE);
        loginBtn.setForeground(Color.WHITE);
        loginBtn.setFont(new Font("Arial", Font.BOLD, 16));
        loginBtn.addActionListener(this);
        add(loginBtn);

        
        resetBtn = new JButton("Reset");
        resetBtn.setBounds(190, 270, 110, 40);
        resetBtn.setBackground(Color.GRAY);
        resetBtn.setForeground(Color.WHITE);
        resetBtn.setFont(new Font("Arial", Font.BOLD, 16));
        resetBtn.addActionListener(this);
        add(resetBtn);

        
        exitBtn = new JButton("Exit");
        exitBtn.setBounds(330, 270, 110, 40);
        exitBtn.setBackground(Color.RED);
        exitBtn.setForeground(Color.WHITE);
        exitBtn.setFont(new Font("Arial", Font.BOLD, 16));
        exitBtn.addActionListener(this);
        add(exitBtn);

       
        setVisible(true);
    }

   
    public void actionPerformed(ActionEvent e) {

      
        if (e.getSource() == loginBtn) {

            String username = userField.getText();
            String password = passField.getText();

            
            if (username.equals("project") && password.equals("0000")) {

                JOptionPane.showMessageDialog(
                        this,
                        "Login Successful!"
                );

               
                new Dashboard();

                
                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Invalid Username or Password"
                );
            }
        }

       
        if (e.getSource() == resetBtn) {

            userField.setText("");
            passField.setText("");

        }

       
        if (e.getSource() == exitBtn) {

            System.exit(0);

        }
    }
}
    
  