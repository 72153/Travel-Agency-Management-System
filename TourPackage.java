/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelagencymanagementsystem;

/**
 *
 * @author HP
 */
public class TourPackage {
    private String packageId;
    private String packageName;
    private String destination;
    private int durationDays;
    private double pricePerPerson;
    private int availableSeats;

    
    public TourPackage(String packageId, String packageName, String destination,
                       int durationDays, double pricePerPerson, int availableSeats) {
        this.packageId = packageId;
        this.packageName = packageName;
        this.destination = destination;
        this.durationDays = durationDays;
        this.pricePerPerson = pricePerPerson;
        this.availableSeats = availableSeats;
    }

    
    public String getPackageId()      { 
        return packageId; 
    }
    public String getPackageName()    { 
        return packageName; 
    }
    public String getDestination()    { 
        return destination; 
    }
    public int getDurationDays()      { 
        return durationDays; 
    }
    public double getPricePerPerson() { 
        return pricePerPerson; 
    }
    public int getAvailableSeats()    { 
        return availableSeats; 
    }

 
    public void setPackageName(String packageName)       { 
        this.packageName = packageName; 
    }
    public void setDestination(String destination)       { 
        
        this.destination = destination; 
    }
    public void setDurationDays(int durationDays)        { 
        this.durationDays = durationDays; 
    }
    public void setPricePerPerson(double pricePerPerson) { 
        this.pricePerPerson = pricePerPerson; 
    }
    public void setAvailableSeats(int seats)             { 
        this.availableSeats = seats; 
    }

   
    public boolean bookSeat() {
        if (availableSeats > 0) {
            availableSeats--;
            return true;
        }
        return false;
    }

   
    public void cancelSeat() { availableSeats++; }

    
    public String toFileString() {
        return packageId + "," + packageName + "," + destination + ","
             + durationDays + "," + pricePerPerson + "," + availableSeats;
    }

   
    public String[] toTableRow() {
        return new String[]{ packageId, packageName, destination,
                             durationDays + " days",
                             "Rs. " + pricePerPerson,
                             String.valueOf(availableSeats) };
    }

    
    public static TourPackage fromFileString(String line) {
        String[] p = line.split(",");
        if (p.length < 6) return null;
        return new TourPackage(p[0], p[1], p[2],
                               Integer.parseInt(p[3]),
                               Double.parseDouble(p[4]),
                               Integer.parseInt(p[5]));
    }
}