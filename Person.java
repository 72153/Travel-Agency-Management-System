/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelagencymanagementsystem;

/**
 *
 * @author HP
 */
public abstract class Person {
     
    private String name;
    private String email;
    private String phone;

   
    public Person(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;
    }

    public String getName()  
    { 
        return name; }
    public String getEmail() 
    {
        
        return email; }
    public String getPhone() 
    { 
        return phone; }

    public void setName(String name)   
    { 
        this.name = name; }
    public void setEmail(String email) 
    { 
        this.email = email; }
    public void setPhone(String phone) 
    { 
        this.phone = phone; }

    
    public abstract String getRole();

    @Override
    public String toString() {
        return name + "," + email + "," + phone;
    }
}

