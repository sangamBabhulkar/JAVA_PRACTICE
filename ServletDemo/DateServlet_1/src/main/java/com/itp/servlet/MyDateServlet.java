package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Date;

import jakarta.servlet.GenericServlet;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

public class MyDateServlet extends GenericServlet{

	@Override
	public void service(ServletRequest req, ServletResponse res) throws ServletException, IOException {
		
		//get printwriter stream by calling res.getwriter() by having
		//response as a destination
		PrintWriter pw = res.getWriter();
		
		//request processing and response generation logic 
		Date d = new Date();//system date and time
		
		pw.println("<h1>Date and time is ::"+d+"</h1>");
		pw.close();
		
	}

}
