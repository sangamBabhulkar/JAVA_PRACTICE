package tester;

import java.sql.Date;
import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;
import dao.EmployeeDaoImpl;
import pojo.Employee;

public class AddEmployeeDetailsTest {
	public static void main(String args[])
	{
		try(Scanner sc = new Scanner(System.in)){
			//creating single turn DAO class instance.
			EmployeeDaoImpl e = new EmployeeDaoImpl();
			
			System.out.println("Enter details name, address,salary,dept_id,join_date,yyyy-mm-dd");
			String msg=e.addEmployeeDetails(new Employee(sc.next(),sc.next(),sc.nextDouble(),sc.next(),Date.valueOf(sc.next())));
			System.out.println("Records insertion status"+msg);
			e.close();
		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
	}
}
