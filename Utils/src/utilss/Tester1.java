package utilss;

import java.sql.Connection;
import java.sql.SQLException;

import static utilss.JDustils.getConnection;

public class Tester1 {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		try(Connection con=getConnection())
		{
			System.out.println("Establish connection"+con);
		}
		catch (SQLException e) {
			e.printStackTrace();
		}
	}

}
