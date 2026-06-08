/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelagencymanagementsystem;

/**
 *
 * @author HP
 */
public class Booking {
    
    private final String bookingId;
    private final String customerId;
    private final String packageId;
    private final int persons;
    private final double totalAmount;
    private final String travelDate;
    private String status; 

    
    public Booking(String bookingId, String customerId, String packageId,int persons, double totalAmount, String travelDate) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.packageId = packageId;
        this.persons = persons;
        this.totalAmount = totalAmount;
        this.travelDate = travelDate;
        this.status = "Confirmed"; 
    }

   
    public String getBookingId()    
    { 
        return bookingId; }
    public String getCustomerId()   {
        return customerId; 
    }
    public String getPackageId()    { 
        return packageId; 
    }
    public int getPersons()         {
        return persons; 
    }
    public double getTotalAmount()  {
        return totalAmount; 
    }
    public String getTravelDate()   {
        return travelDate; 
    }
    public String getStatus()       { 
        return status; 
    }

   
    public void setStatus(String status) {
        this.status = status; 
    }

   
    public String toFileString() {
        return bookingId + "," + customerId + "," + packageId + ","+ persons + "," + totalAmount + "," + travelDate + "," + status;
    }

   
    public String[] toTableRow() {
        return new String[]{ bookingId, customerId, packageId,String.valueOf(persons),"Rs. " + totalAmount,travelDate, status };
    }

    
    public static Booking fromFileString(String line) {
        String[] p = line.split(",");
        if (p.length < 7) return null;
        Booking b = new Booking(p[0], p[1], p[2],
                                Integer.parseInt(p[3]),
                                Double.parseDouble(p[4]),
                                p[5]);
        b.setStatus(p[6]);
        return b;
    }
}
