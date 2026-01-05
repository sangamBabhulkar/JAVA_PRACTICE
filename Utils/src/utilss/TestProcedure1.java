package utilss;

import static utilss.JDustils.getConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;

public class TestProcedure1 {

	
	public static void main(String[] args) throws SQLException {
		String sql="{call insert2(?,?)}";
		try(Scanner sc=new Scanner(System.in);
				Connection con=getConnection();	){
		CallableStatement cst=con.prepareCall(sql);
			
			cst.setInt(1,2);
			cst.setString(2,"sql");
			cst.execute();
			
		}
				
	}

}
