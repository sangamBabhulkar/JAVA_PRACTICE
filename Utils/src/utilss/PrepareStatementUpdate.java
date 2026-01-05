package utilss;

import static utilss.JDustils.getConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Scanner;

public class PrepareStatementUpdate {
	private static final String sql = "update employee set name=? where id= ?";
	public static void main(String  args[])
	{
		try (Scanner sc = new Scanner(System.in);
	             Connection con = getConnection();
	             PreparedStatement pst = con.prepareStatement(sql);
		
				){
			System.out.println("Enter empid");
			pst.setInt(2, sc.nextInt());
			System.out.println("Enter empid");
			pst.setInt(1, sc.nextInt());
			
			result = pst.executeUpdate();
			
			 System.out.println("Value of result is " + result);

             if (result == 0) {
                 System.out.println("Record not inserted");
             } else {
                 System.out.println("Record inserted");
             }
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
