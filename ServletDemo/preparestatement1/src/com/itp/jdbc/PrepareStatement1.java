package com.itp.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PrepareStatement1 {

	public static void main(String[] args) {
		try {
			Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","2004");
			if(con != null) {
				System.out.println("Connection Establish");
				Statement st = con.createStatement();
				
				ResultSet rs = st.executeQuery("select * from myemp");
					while(rs.next()) {
						System.out.println("details are "+rs.getInt(1)+" "+rs.getString(2)+" "+rs.getString(3)+" "+rs.getDouble(4)+" "+rs.getString(5)+" "+rs.getDate(6)
						);
					}
					}

		
			}catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			}
		} 

	