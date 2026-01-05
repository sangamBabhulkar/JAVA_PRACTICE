package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import static utils.DBUtils.getConnection;
import pojo.Student;

public class EmployeeDaoImpl implements IEmployeeDAO {
	private Connection con;
	private PreparedStatement ps1;

	 EmployeeDaoImpl() throws SQLException
	 {
		 con=getConnection();
		 String sql1="insert into student values(default,?,?,?,?)";
		 ps1=con.prepareStatement(sql1);
	 }
	
	
	@Override
	public String addStudentDetails(Student e) throws SQLException {
		ps1.setString(1, e.getName());
		ps1.setString(2, e.getAddr());
		ps1.setDouble(3, e.getSalary());
		ps1.setString(4,e.getDeptid());
		int count = ps1.executeUpdate();
		if(count == 1)
			return "Record inserted successfully";
		else
			return "REcord not inserted successfully";
	}
	public void close()
	{
		if(ps1!=null)
			ps1.close();
		if(con!=null)
			con.close();
		System.out.println("Employee dao layer closed");
	}



}
