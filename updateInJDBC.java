package com.demo;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
	
import java.sql.SQLException;
	
import java.util.Scanner;

	public class updateInJDBC {
	    public static void main(String[] args) {
	        String url = "jdbc:mysql://localhost:3306/testdb";
	        String user = "root";
	        String password = "YOUR_PASSWORD_HERE";

	        String query = "UPDATE students SET name = ?, age = ? WHERE id = ?";
	        Scanner sc = new Scanner(System.in);

	        try (Connection con = DriverManager.getConnection(url, user, password);
	             PreparedStatement ps = con.prepareStatement(query)) {

	            System.out.println("Connected to database!");

	            System.out.print("Enter student ID to update: ");
	            int id = sc.nextInt();
	            sc.nextLine(); 

	            System.out.print("Enter new student name: ");
	            String name = sc.nextLine();

	            System.out.print("Enter new student age: ");
	            int age = sc.nextInt();

	            ps.setString(1, name);
	            ps.setInt(2, age);
	            ps.setInt(3, id);

	            int count = ps.executeUpdate();
	            if (count > 0) {
	                System.out.println("Record updated successfully!");
	            } else {
	                System.out.println("No record found with ID: " + id);
	            }

	        } catch (SQLException e) {
	            e.printStackTrace();
	        } finally {
	            sc.close();
	        }
	    }
	}


