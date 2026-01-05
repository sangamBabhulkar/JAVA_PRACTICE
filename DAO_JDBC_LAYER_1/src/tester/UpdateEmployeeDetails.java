package tester;

import java.sql.Date;
import java.sql.SQLException;
import java.util.Scanner;

import dao.EmployeeDaoImpl;
import pojo.Employee;

public class UpdateEmployeeDetails {
	public static void main(String args[])
	{
		try(Scanner sc = new Scanner(System.in)){
			EmployeeDaoImpl e = new EmployeeDaoImpl();
			System.out.println("Enter details empid updated deptid,updated salary");
			String msg =e.updateEmployeeDetails(sc.nextInt(), sc.next(),sc.nextDouble());
			System.out.println("record updated status "+msg);
			e.close();
			
			
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
}
