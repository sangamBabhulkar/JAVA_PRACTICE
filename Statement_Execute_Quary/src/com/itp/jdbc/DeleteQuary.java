package com.itp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;

import java.sql.SQLException;
import java.sql.Statement;

public class DeleteQuary {
	public static void main(String args[]) throws ClassNotFoundException ,SQLException
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","2004");
			

			if(con!=null)
				System.out.println("Establish");		
			Statement st =con.createStatement();
			int x = st.executeUpdate("delete from employee where id=1");
			System.out.println(x);
			if(x==1)
			{
				System.out.println("Record deleted successfully");
			}
			else
			{
				System.out.println("Record not deleted successfully");
			}
		
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
