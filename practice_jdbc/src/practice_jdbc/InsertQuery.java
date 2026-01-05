package practice_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class InsertQuery {
	public static void main(String args[]) throws ClassNotFoundException,SQLException 
	{
		Connection connection = DriverManager.getConnection("jdbc:mysql://localhost:3306/abc","root","2004");
		if(connection!=null)
			System.out.println("Establiosh");
		
		Statement st = connection.createStatement();
		ResultSet rs = st.executeQuery("select * from student");
		while(rs.next())
		{
			System.out.println("Details are "+"id is "+rs.getInt(1)+" name is "+rs.getString(2)+
					" fees is "+rs.getFloat(3));
		}
	}
}
