package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import static utils.DBUtils.getConnection;

import pojo.Employee;

public class EmployeeDaoImpl implements IEmployeeDAO {
	
	private Connection con;//state
	private PreparedStatement ps;
	private PreparedStatement ps1;
	private PreparedStatement ps2;
	private PreparedStatement ps3;
	//constructor will be invoke exactly once by main()
	public EmployeeDaoImpl () throws SQLException
	{
		//get Connection from DBUtils
		con=getConnection();
		String sql="select empid,name,salary,join_date from my_emp  where deptid=? and join_date between ? and ?";
		ps=con.prepareStatement(sql);
		
		
		String sql1="insert into my_emp values(default,?,?,?,?,?)";
		ps1=con.prepareStatement(sql1);
		
		
		String sql2="update my_emp set deptid=?,salary=salary+? where deptid=?";
		ps2=con.prepareStatement(sql2);
		System.out.println("emp dao created");
		
		
		String sql3="delete from my_emp where empid=?";
		ps3=con.prepareStatement(sql3);
		System.out.println("emp dao created");
		
	}

	@Override
	public List<Employee> getEmployeeDetails(String deptid, String beginDate, String endDate) throws SQLException {
		
		//creating empty arraylist
		List<Employee> l = new ArrayList<>();
		//set in params
		ps.setString(1, deptid);
		ps.setDate(2, Date.valueOf(beginDate));
		ps.setDate(3, Date.valueOf( endDate));
		
		try(ResultSet rs = ps.executeQuery()){
			while(rs.next()) {
				l.add(new Employee (rs.getInt(1),rs.getString(2),rs.getDouble(3),rs.getDate(4)));
			}
		
		return l;
		}
	}//end of method
	
	
	
	@Override
	public String addEmployeeDetails(Employee e) throws SQLException {
		ps1.setString(1,e.getName());
		ps1.setString(2,e.getAddress());
		ps1.setDouble(3,e.getSalary());
		ps1.setString(4,e.getDeptId());
		ps1.setDate(5,e.getJoinDate());
		int count = ps1.executeUpdate();
		if(count==1)
			return "record inserted";
		else
			return "record not inserted";
	}

	
	@Override
	public String updateEmployeeDetails(int empid, String deptid, Double salary) throws SQLException {
			ps2.setString(1, deptid);
			ps2.setDouble(2, salary);
			ps2.setInt(3, empid);
			int count = ps2.executeUpdate();
			if( count == 1)
				return "Record updated";
			else
				return "record not updated";
		}

	
	@Override
	public String deleteEmployeeDetails(int empid) throws SQLException {
		ps3.setInt(1, empid);
		int count = ps3.executeUpdate();
		if(count == 1)
			return "Recoud deleted";
		else
			return "record not deleted ";
	}
	
	
	public void close() throws SQLException {
		if(ps!=null)
			ps.close();
		if(ps1!=null)
			ps1.close();
		if(ps2!=null)
			ps2.close();
		if(ps3!=null)
			ps3.close();
		if(con!=null)
			con.close();
		System.out.println("emp dao layer closed");
	}

	}

