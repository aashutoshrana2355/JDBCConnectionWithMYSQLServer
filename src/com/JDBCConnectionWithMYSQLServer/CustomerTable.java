package com.JDBCConnectionWithMYSQLServer;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
public class CustomerTable {
	static final String DB_URL = "jdbc:mysql://localhost:3306/seleniumtestdatabase";
	static final String USER = "root";
	static final String PASS = "Coforge@123456";
	static final String QUERY = "Insert into CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) values (198,'Roberts','1944-03-21 00:00:00',145);";
	public static void main(String[] args) throws SQLException {
		//Create Connection
		Connection conn = DriverManager.getConnection(DB_URL, USER, PASS);
		
		//Create Statement Query
		Statement stmt = conn.createStatement();
//		stamt.execute(QUERY);
		
		
		//Insert minimum 10 values into the table
        String[] sqlQueries = {
            "INSERT INTO CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) VALUES (189,'Roberts','1944-03-21 00:00:00',145);",
            "INSERT INTO CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) VALUES (199,'Smith','1980-07-15 00:00:00',146);",
            "INSERT INTO CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) VALUES (200,'Johnson','1975-11-30 00:00:00',147);",
            "INSERT INTO CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) VALUES (201,'Williams','1990-01-10 00:00:00',148);",
            "INSERT INTO CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) VALUES (202,'Brown','1965-05-25 00:00:00',149);",
            "INSERT INTO CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) VALUES (203,'Jones','1988-09-12 00:00:00',150);",
            "INSERT INTO CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) VALUES (204,'Garcia','1972-03-03 00:00:00',151);",
            "INSERT INTO CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) VALUES (205,'Miller','1995-12-20 00:00:00',152);",
            "INSERT INTO CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) VALUES (206,'Davis','1983-06-18 00:00:00',153);",
            "INSERT INTO CUST_NEW (CUSTOMER_ID,CUST_LAST_NAME,DATE_OF_BIRTH,ACCOUNT_MGR_ID) VALUES (207,'Martinez','1978-08-08 00:00:00',154);"
        };
        // Printing and executing all queries
        for (String query : sqlQueries) {
        	stmt.execute(query);
            System.out.println(query);
        }
      //Close Connection
  		conn.close();
  		System.out.println("Statement Executed : Inserted Value Successfully");
    }
}

