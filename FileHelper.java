
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.travelagencymanagementsystem;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author HP
 */
public class FileHelper {
    
   
    public static void writeFile(String filename, List<String> lines) {
        try {
            
            BufferedWriter writer = new BufferedWriter(new FileWriter(filename, false));
            for (String line : lines) {
                writer.write(line);
                writer.newLine(); 
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error writing file: " + filename);
            e.printStackTrace();
        }
    }

    
    public static List<String> readFile(String filename) {
        List<String> lines = new ArrayList<>();
        try {
            File file = new File(filename);
            if (!file.exists()) return lines;

            BufferedReader reader = new BufferedReader(new FileReader(file));
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    lines.add(line); 
                }
            }
            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + filename);
            e.printStackTrace();
        }
        return lines;
    }

    public static void appendToFile(String filename, String newLine) {
        try {
            // FileWriter with true = append mode
            BufferedWriter writer = new BufferedWriter(new FileWriter(filename, true));
            writer.write(newLine);
            writer.newLine();
            writer.close();
        } catch (IOException e) {
            System.out.println("Error appending to file: " + filename);
            e.printStackTrace();
        }
    }
}

