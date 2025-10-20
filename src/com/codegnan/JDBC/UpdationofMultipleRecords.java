package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UpdationofMultipleRecords {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/JFS30_32";
    static final String userName="root";
    static final String password="root";
	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbc_Url, userName, password);
				 Statement statement=connection.createStatement()){
			 Scanner sc = new Scanner(System.in);

					System.out.println("Enter number of records to update:");
					int numberOfRecords = sc.nextInt();

					for (int i = 0; i < numberOfRecords; i++) {
						System.out.println("\nEnter details for record " + (i + 1) + ":");

						System.out.println("Enter employee number to update:");
						int eno = sc.nextInt();

						System.out.println("Enter new employee name:");
						String ename = sc.next();

						System.out.println("Enter new employee salary:");
						double esal = sc.nextDouble();

						System.out.println("Enter new employee address:");
						String eaddr = sc.next();

						String updateSql = "UPDATE employee SET ename = '" + ename + 
						                   "', esal = " + esal + 
						                   ", eaddr = '" + eaddr + 
						                   "' WHERE eno = " + eno;

						int rowsAffected = statement.executeUpdate(updateSql);

						if (rowsAffected == 1) {
							System.out.println("Record " + (i + 1) + " updated successfully!");
						} else {
							System.out.println("No record found for employee number: " + eno);
						}
					}
		}catch(SQLException e) {
					 e.printStackTrace();
				 }
	}

}
