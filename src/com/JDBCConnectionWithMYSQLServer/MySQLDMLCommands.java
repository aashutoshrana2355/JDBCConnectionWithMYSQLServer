package com.JDBCConnectionWithMYSQLServer;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class MySQLDMLCommands {
	static final String QUERY = "select distinct(job)from emp";
	
	public static void main(String args[]) throws SQLException
	{
		try(Connection con = DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/SeleniumTestDatabase","root","Coforge@123456");
				Statement stmt = con.createStatement();
				ResultSet rs = stmt.executeQuery(QUERY);)
		{
			while(rs.next())
			{
				System.out.println(rs.getString("Job"));
			}
			rs.close();
		}catch(SQLException e)
		{
			e.printStackTrace();
		}
		System.out.print("Statement Executed");
	}
}
