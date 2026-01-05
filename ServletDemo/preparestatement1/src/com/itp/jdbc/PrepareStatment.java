package com.itp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class PrepareStatment {

	public static void main(String[] args) {
		try {
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","2004");
			if(con != null) {
				System.out.println("Connection Establish");
				
				Statement st = con.createStatement();
				int x = st.executeUpdate("delete from emp where id=101");
				if(x==1)
				{
					System.out.println("delete successfully full enjoy");
				}
				else {
					System.out.println("not deleted maro");
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
