/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelagencymanagementsystem;

/**
 *
 * @author HP
 */
public class Customer extends Person{
    
    private String customerId;
    private String passportNumber;

    // Constructor
    public Customer(String customerId, String name, String email, String phone, String passportNumber) {
        super(name, email, phone); 
        this.customerId = customerId;
        this.passportNumber = passportNumber;
    }

   
    public String getCustomerId()     
    { 
        return customerId; 
    }
    public String getPassportNumber() { 
        return passportNumber; 
    }

   
    public void setPassportNumber(String passportNumber) {
        this.passportNumber = passportNumber; 
    }

    
    @Override
    public String getRole() {
        return "Customer";
    }

    
    public String toFileString() {
        return customerId + "," + getName() + "," + getEmail() + "," + getPhone() + "," + passportNumber;
    }

    
    public String[] toTableRow() {
        return new String[]{ customerId, getName(), getEmail(), getPhone(), passportNumber };
    }

    
    public static Customer fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length < 5) return null;
        return new Customer(parts[0], parts[1], parts[2], parts[3], parts[4]);
    }
}