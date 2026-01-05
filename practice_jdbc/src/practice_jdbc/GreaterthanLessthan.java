package practice_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class GreaterthanLessthan {
	public static void main(String args[]) throws SQLException
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter start range of student fees");
		float Startfees = sc.nextFloat();
		System.out.println("Enter end range of student fees");
		float endfees = sc.nextFloat();
		
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/abc","root","2004");
		Statement st = connection.createStatement();
		
		String queary = "select id,name,fees from student where fees >= "+Startfees+" and fees <="+endfees;
		System.out.println(queary);
		ResultSet rs = st.executeQuery(queary);
		while(rs.next())
		{
			System.out.println("hi");
			System.out.println(rs.getInt(1)+" "+rs.getString(2)+" "+rs.getFloat(3));
//			System.out.println("ID: " + rs.getInt(1) +
//                    ", Name: " + rs.getString(2) +
//                    ", Fees: " + rs.getFloat(3));
		}
	}
}
