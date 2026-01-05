package practice_jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class DeleteQuery {
	public static void main(String arhs[]) throws SQLException
	{
		Connection con = DriverManager.getConnection("jdbc:mysql://localhost:3306/abc","root","2004");
		Statement st = con.createStatement();
		int x = st.executeUpdate("Delete from student where id = 3");
		if(x==1)
			System.out.println("record deleted successfully");
		else
			System.out.println("Record not deleted successfully");
		
	}
}
