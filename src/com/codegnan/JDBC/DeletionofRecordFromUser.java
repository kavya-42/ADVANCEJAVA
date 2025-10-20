package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class DeletionofRecordFromUser {
	static final String jdbc_Url="jdbc:mysql://localhost:3306/JFS30_32";
    static final String userName="root";
    static final String password="root";
	public static void main(String[] args) {
		try(Connection connection = DriverManager.getConnection(jdbc_Url, userName, password);
				 Statement statement=connection.createStatement()){
			 Scanner sc = new Scanner(System.in);

					System.out.print("Enter employee number to delete: ");
					int eno = sc.nextInt();

					// SQL delete query
					String deleteSql = "DELETE FROM employee WHERE eno = " + eno;

					int rowsAffected = statement.executeUpdate(deleteSql);

					if (rowsAffected == 1) {
						System.out.println("Record deleted successfully!");
					} else {
						System.out.println("No record found with the given employee number.");
					}
		}catch(SQLException e) {
					e.printStackTrace(); 
				 }

	}

}