package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class EmployeeSearchServlet extends HttpServlet{
	private static final String GET_EMP_BY_ENO="select id,name,sal,job from employee where id=?";
	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
		PrintWriter pw = res.getWriter();
		res.setContentType("text/html");
		int no = Integer.parseInt(req.getParameter("eno"));
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try(Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/db1","root","2004");
		PreparedStatement ps = con.prepareStatement(GET_EMP_BY_ENO)){
			if(ps!=null)
				ps.setInt(1, no);
			try(ResultSet rs = ps.executeQuery()){
				if(rs!=null) {
					if(rs.next()) {
						pw.println("<h1 style='color:blue;text-align:center'>Employee Deatils are </h1>");
						pw.println("<b> Employee Number::"+rs.getInt(1)+"</br><br>");
						pw.println("<b> Employee name::"+rs.getString(2)+"</br><br>");
						pw.println("<b> Employee salary::"+rs.getFloat(3)+"</br><br>");
						pw.println("<b> Employee desg::"+rs.getString(4)+"</br><br>");
					}
					else {
						pw.println("<h1 style='color=red:text-alig:center'>Employee Not Found</h1>");
					}
				}
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		
	}
}
