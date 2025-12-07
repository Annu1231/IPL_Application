/**
 * 
 */
package com.ipl.dto;

import java.sql.Connection;
import java.sql.DriverManager;

/**
 Anoop 
 04-Dec-2025 
 6:45:36 pm 

 */
public class DBConnector {

	static Connection con;
	
	public static Connection getDbConnection()
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url="jdbc:mysql://localhost/ipl?createDatabaseIfNotExist=true";
			String mysqlId="root";
			String pass="root";
			con = DriverManager.getConnection(url, mysqlId, pass);
			return con;
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
}
