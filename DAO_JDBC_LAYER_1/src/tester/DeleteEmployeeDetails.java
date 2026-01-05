package tester;

import java.sql.Date;
import java.sql.SQLException;
import java.util.Scanner;

import dao.EmployeeDaoImpl;
import pojo.Employee;

public class DeleteEmployeeDetails {
	public static void main(String args[])
	{
		try(Scanner sc = new Scanner(System.in)){
			EmployeeDaoImpl e = new EmployeeDaoImpl();
			System.out.println("Enter Empid");
			String msg= 	e.deleteEmployeeDetails(sc.nextInt());
			System.out.println("deleted successfully "+msg);
			e.close();

		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
}
