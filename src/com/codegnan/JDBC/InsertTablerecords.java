package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class InsertTablerecords {
	
	static final String jdbc_Url="jdbc:mysql://localhost:3306/JFS30_32";
    static final String userName="root";
    static final String password="root";
	public static void main(String[] args) {
		try(Connection connection = 
				DriverManager.getConnection(jdbc_Url, userName, password);
				Statement statement = connection.createStatement()){
			Scanner sc = new Scanner(System.in);
			System.out.println("enter number of records to insert:");
			int numberofrecords=sc.nextInt();
			for(int i=0;i<numberofrecords;i++) {
				System.out.println("enter deatils for records: "+(i+1));
			System.out.println("enter employee number:");
			int eno=sc.nextInt();
			System.out.println("enter employee name: ");
			String ename=sc.next();
			System.out.println("enter employee salary:");
			double esal=sc.nextDouble();
			System.out.println("enter employee addresss");
			String eaddr=sc.next();
			
		String insertSql="insert into employee(eno,ename,esal,eaddr)"
				+"values("+eno+",'"+ename+"',"+esal+",'"+eaddr+"')";
			int rowsAffected=statement.executeUpdate(insertSql);
			if(rowsAffected==1) {
				System.out.println("Record "+(i+1)+"inserted successfulyy");
			}else {
				System.out.println("failed to insert records");
			}
		}
		}catch(SQLException e) {
			e.printStackTrace();
		}
	}

}
