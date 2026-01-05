package tester;

import java.sql.Date;
import java.sql.SQLException;
import java.util.Scanner;

import dao.EmployeeDaoImpl;
import pojo.Student;

public class AddStudentDetails {
	public static void main(String args[])
	{
		try(Scanner sc = new Scanner(System.in)){
			EmployeeDaoImpl e = new EmployeeDaoImpl();
			System.out.println("Enter details name,address,sal,deptid");
			String msg = e.addStudentDetails(sc.next(),sc.next(),sc.nextDouble(),sc.next());
			e.close();

		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
}
