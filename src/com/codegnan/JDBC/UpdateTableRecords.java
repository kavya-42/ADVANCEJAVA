package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class UpdateTableRecords {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/JFS30_32";
    static final String userName="root";
    static final String password="root";
public static void main(String[] args) {
	try(Connection connection = DriverManager.getConnection(jdbc_Url, userName, password);
			 Statement statement=connection.createStatement()){
		String updateSql = "UPDATE employee SET esal = 75000, eaddr = 'Bangalore' WHERE eno = 111";

		int rowsAffected = statement.executeUpdate(updateSql);

		if (rowsAffected > 0) {
			System.out.println("Record updated successfully!");
		} else {
			System.out.println("No record found to update.");
		}
	}catch(SQLException e) {
		e.printStackTrace();
	}
	
}
}
