package tester;

import java.sql.SQLException;
import java.util.Scanner;

import dao.BankAccountDaoImpl;

public class BankAccountTester {
	public static void main(String args[]) throws SQLException
	{
		try(Scanner sc = new Scanner(System.in)){
			BankAccountDaoImpl i = new BankAccountDaoImpl();
			System.out.println("Enter details source acctno,dest accno,amt to be transfered");
			String msg = i.transferFunds(sc.nextInt(), sc.nextInt(), sc.nextDouble());
			System.out.println(msg);
			i.close();
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
}
