package dao;

import java.sql.SQLException;
import java.util.List;

import pojo.Employee;

public interface IEmployeeDAO {
	//add a method declaration for getting employee details
	List<Employee> getEmployeeDetails(String deptid,String begindate,String endDate)
	throws SQLException;
	
	String addEmployeeDetails(Employee e) throws SQLException;
	
	String updateEmployeeDetails(int empid,String deptid,Double sal) throws SQLException;
	
	String deleteEmployeeDetails(int empid) throws SQLException;
}
