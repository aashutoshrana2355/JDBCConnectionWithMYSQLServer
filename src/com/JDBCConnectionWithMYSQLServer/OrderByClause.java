package com.JDBCConnectionWithMYSQLServer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class OrderByClause {
	
	public static void main(String args[]) throws SQLException
	{
		{
		Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/SeleniumTestDatabase","root","Coforge@123456");
		
		//create Statement/Query
		Statement stmt = con.createStatement();
		String s = "select * from emp order by ename";
		stmt.execute(s);
		ResultSet rs = stmt.executeQuery(s);
		while(rs.next())
		{
		System.out.println(rs.getString("ename"));
		}
		//close Connection
		con.close();
		System.out.println("Statement Executed");
	}
	}
}
