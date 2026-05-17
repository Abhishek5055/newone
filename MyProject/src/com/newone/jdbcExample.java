package com.newone;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class jdbcExample {
	public static void main(String[] args) throws ClassNotFoundException, SQLException {
		//step1:register the driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		//step2:Establish the connection
		Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/unisoft","root","Abhi@#1234");
		System.out.println("connection created");
	}
}
