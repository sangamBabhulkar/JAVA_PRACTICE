package p1;

import java.sql.Connection;
import java.sql.Date;
import java.sql.SQLException;
import java.util.Scanner;

import static utility.DBUtiltiy.getConnection;

public class Prepared_batchupdate_txmngt {
	Connection con=null;
	
	public static void main(String arhs[]) {
		String sql1="Update account set balance=balance-? where acc_no=?";
		String sql2="Update account set balance=balance+? where acc_no=?";
		
	try(Scanner sc = new Scanner(System.in)){
		Connection con = getConnection();
		con.setAutoCommit(false);//disable autocomit mode
		prepareStatement pst1 = con.prepareStatement(sql1);
		prepareStatement pst2 = con.prepareStatement(sql2);
		
		System.out.println("Enter amount")
	
			
		}
	}
	catch(SQLException e)
	{
		e.printStackTrace();
	}
	}

