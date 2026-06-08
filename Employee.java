/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelagencymanagementsystem;

/**
 *
 * @author HP
 */
public class Employee extends Person{
      private String employeeId;
    private String designation; 
    private double salary;

    
    public Employee(String employeeId, String name, String email, String phone,
                    String designation, double salary) {
        super(name, email, phone);
        this.employeeId = employeeId;
        this.designation = designation;
        this.salary = salary;
    }

    
    public String getEmployeeId() {
        return employeeId; 
    }
    public String getDesignation(){
        return designation; 
    }
    public double getSalary()     { 
        return salary; 
    }

  
    public void setDesignation(String designation) { 
        this.designation = designation; 
    }
    public void setSalary(double salary)           { 
        this.salary = salary; 
    }

    
    @Override
    public String getRole() {
        return designation; 
    }

   
    public String toFileString() {
        return employeeId + "," + getName() + "," + getEmail() + ","
             + getPhone() + "," + designation + "," + salary;
    }

   
    public String[] toTableRow() {
        return new String[]{ employeeId, getName(), getEmail(), getPhone(),
                             designation, String.valueOf(salary) };
    }

   
    public static Employee fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length < 6) return null;
        return new Employee(parts[0], parts[1], parts[2], parts[3],
                            parts[4], Double.parseDouble(parts[5]));
    }
}
