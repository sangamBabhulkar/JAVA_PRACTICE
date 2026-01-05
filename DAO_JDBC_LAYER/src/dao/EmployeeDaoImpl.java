package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import com.mysql.cj.xdevapi.PreparableStatement;

import static utils.DBUutils.getConnection;

import pojo.Employee;

public class EmployeeDaoImpl implements IEmployeeDAO {
	
	private Connection con;//state
	private PreparedStatement ps;
//	private PreparedStatement ps1;
	//constructor will be invoke exactly once by main()
	public EmployeeDaoImpl() throws SQLException
	{
		//get Connection from dbutils
		con=getConnection();
		String sql="select empid,name,salary,join_date from my_emp  where deptid=? and join_date between ? and ?";
		ps=con.prepareStatement(sql);
		System.out.println("emp DAO created");
		
//		String sql1="insert into my_emp values(default,?,?,?,?,?)";
//		ps1=con.prepareStatement(sql1);
//		System.out.println("Employee DAO created");
	}
	
	

	@Override
	public List<Employee> getEmployeeDetails(String deptid, String beginDate, String endDate) throws SQLException {
		// TODO Auto-generated method stub
//		return null;
//	}
		@Override
		public String addEmployeeDetails(Employee e) throws SQLException {
			// TODO Auto-generated method stub
			return null;
		
	//creating empty arraylist 
	List<Employee> l = new ArrayList<>();
	//set In params
	ps.setString(1, deptid);
	ps.setDate(2,Date.valueOf(beginDate));
	ps.setDate(3,Date.valueOf(endDate));
	
	try(ResultSet rs=ps.executeQuery()){
		while(rs.next()) {
		l.add(new Employee(
		rs.getInt(1),
		rs.getString(2),
		rs.getDouble(3),
		rs.getDate(4)));
		}
	}
	return l;
}
//end of method 
//@Override
//public String addEmployeeDetails(Employee e) throws SQLException {
//	
//	ps1.setString(1, e.getName());
//	ps1.setString(2,e.getAddress());
//	ps1.setDouble(3, e.getSalary());
//	ps1.setString(4, e.getDeptId());
//	ps1.setDate(5, e.getJoindate());
//	
//	int count =ps1.executeUpdate();
//	if(count==1)
//		return "Record inserted";
//	else
//		return "Record not inserted";
//}

public void close() throws SQLException
{
	if(ps!=null)
		ps.close();
//	if(ps1!=null)
//		ps1.close();
	if(con!=null)
		con.close();
	System.out.println("Employee DAO layer closed");
}












}

