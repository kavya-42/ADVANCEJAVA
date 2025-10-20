package com.codegnan.JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class SelectAllRows {

	static final String jdbc_Url="jdbc:mysql://localhost:3306/JFS30_32";
    static final String userName="root";
    static final String password="root";
	public static void main(String[] args) {
	 try(Connection connection = DriverManager.getConnection(jdbc_Url, userName, password);
			 Statement statement=connection.createStatement()){
		 
		 String selectQuery="select*from employee";
		 ResultSet res=statement.executeQuery(selectQuery);
		 System.out.println("ENO\tENAME\tESAL\tEADDR");
		 System.out.println("==============================");
		 while(res.next()) {
			 int eno=res.getInt(1);
			 String ename=res.getString(2);
			 double esal=res.getDouble(3);
			 String eaddr=res.getString(4);
			 System.out.println(eno+"\t"+ename+"\t"+esal+"\t"+eaddr);
		 } 
	 }catch(SQLException e) {
		 e.printStackTrace();
	 }

	}

}
