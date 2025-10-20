package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class UpdationfromEndUser {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/JFS30_32";
    static final String userName="root";
    static final String password="root";
	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbc_Url, userName, password);
				 Statement statement=connection.createStatement()){
			      Scanner sc = new Scanner(System.in);
					System.out.println("Enter employee number to update:");
					int eno = sc.nextInt();
					System.out.println("Enter new employee name:");
					String ename = sc.next();
					System.out.println("Enter new employee salary:");
					double esal = sc.nextDouble();
					System.out.println("Enter new employee address:");
					String eaddr = sc.next();
					// Update query
					String updateSql = "UPDATE employee SET ename = '" + ename + 
					                   "', esal = " + esal + 
					                   ", eaddr = '" + eaddr + 
					                   "' WHERE eno = " + eno;

					int rowsAffected = statement.executeUpdate(updateSql);
					if (rowsAffected > 0) {
						System.out.println("Record updated successfully!");
					} else {
						System.out.println("No record found with given employee number.");
					}
		}catch(SQLException e){
			e.printStackTrace();
		}

	}

}

