package com.itp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class StatementTest {
	public static void main(String args[]) throws ClassNotFoundException ,SQLException
	{
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","2004");
			
//			Statement statement = con.createStatement();
//			ResultSet rs = statement.executeQuery("select * from employee");
			if(con!=null)
				System.out.println("Establish");		
			Statement st =con.createStatement();
			ResultSet rs = st.executeQuery("select * from employee");
			while(rs.next())
			{
				System.out.println("details are "+"id is"+ rs.getInt(1)+" "+"name is"+ rs.getString(2)+" "+"salary is "+ rs.getFloat(3));
			}
			
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
