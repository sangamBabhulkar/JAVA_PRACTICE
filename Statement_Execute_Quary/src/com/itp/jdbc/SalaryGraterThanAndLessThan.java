package com.itp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class SalaryGraterThanAndLessThan {
	public static void main(String args[]) throws ClassNotFoundException ,SQLException
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter start range of emp sal");
		float startSal=sc.nextFloat();
		System.out.println("Enter end range of emp sal");
		float endSal=sc.nextFloat();
		
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","2004");
		
//		if(con!=null)
//			System.out.println("Establish");		
		Statement st =con.createStatement();
		
		String query = "select id,name,sal from employee where sal>="+startSal+" and sal<="+endSal;
		System.out.println(query);
		ResultSet rs = st.executeQuery(query);
		while(rs.next())
		{
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getFloat(3));
		}
		
	}
}
