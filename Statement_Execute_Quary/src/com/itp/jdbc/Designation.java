package com.itp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Designation {
	public static void main(String args[]) throws ClassNotFoundException ,SQLException
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter desg1");
		String desg1=sc.next();//clerk
		System.out.println("Enter desg2");
		String desg2=sc.next();//employee

		//convert input values of for required for sql Query
		desg1="'"+desg1+"'";
		desg2="'"+desg2+"'";
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","2004");
		
		if(con!=null)
		System.out.println("Establish");		
		Statement st =con.createStatement();
		String query = "select id,name,sal,job from employee where job in ("+desg1+" ,"+desg2+ ")order by job";
		System.out.println(query);
		ResultSet rs = st.executeQuery(query);
		
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getFloat(3)+" "+rs.getString(4));
		}
	}
}
