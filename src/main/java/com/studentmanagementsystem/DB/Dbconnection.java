package com.studentmanagementsystem.DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Dbconnection {
		public static Connection getConnection() throws SQLException, ClassNotFoundException {
		 	Class.forName("com.mysql.cj.jdbc.Driver");
			Connection connection = DriverManager.getConnection( "jdbc:mysql://localhost:3306/studentmanagementsystem",  "root",  "9209245076");
		return connection;
	}
}
