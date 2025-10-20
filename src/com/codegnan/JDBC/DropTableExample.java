package com.codegnan.JDBC;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DropTableExample {
    static final String jdbc_Url="jdbc:mysql://localhost:3306/JFS30_32";
    static final String userName="root";
    static final String password="root";
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(Connection connection = DriverManager.getConnection(jdbc_Url, userName, password);
			Statement statement=connection.createStatement()){
			String sql="DROP TABLE IF EXISTS EMPLOYEE";
			statement.executeUpdate(sql);
			System.out.println("Table deleted successfully");
		}catch(SQLException e){
			e.printStackTrace();
		}
	}
}
