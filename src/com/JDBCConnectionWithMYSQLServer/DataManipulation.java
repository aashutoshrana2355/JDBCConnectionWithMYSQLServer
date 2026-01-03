package com.JDBCConnectionWithMYSQLServer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DataManipulation {
	//create connection
	public static void main(String args[]) throws SQLException
	{
	Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/SeleniumTestDatabase","root","Coforge@123456");
	
	//create Statement/Query
	Statement stmt = con.createStatement();
	String s = "INSERT INTO book_detl values(5,'SeleniumJava','Test','RC','CFG','S','1992','350.00')";
	stmt.execute(s);
	
	//close Connection
	con.close();
	System.out.println("Statement Executed");
}
}
