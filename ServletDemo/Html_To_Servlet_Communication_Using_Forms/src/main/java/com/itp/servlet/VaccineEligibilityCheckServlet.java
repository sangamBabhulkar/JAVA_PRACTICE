package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class VaccineEligibilityCheckServlet extends HttpServlet{
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws IOException {
		//get printwriter
		PrintWriter pw = res.getWriter();
		//set response content type
		res.setContentType("text/html");
		//read from data (req parameter values)
		String name=req.getParameter("pname");
		int age = Integer.parseInt("pname");
		String address = req.getParameter("paddress");
		if(age < 18)
		{
			pw.println("<h1 style='color:red;text-align:center'>Mr/Miss/Mirss."+name+" You are not aligibale for corona vaccination</h1>");
		}
		else
		{
			pw.println("<h1 style='color:green;text-align:center'>Mr/Miss/Mirss."+name+" you are aligible for corona vaccination</h1>");
		}
	
		pw.println("<a href='http://localhost:8083/HttpServlet_To_Servlet_Communication_Using_Forms/page.html' <img src='https://images.pexels.com/photos/106399/pexels-photo-106399.jpeg?cs=srgb&dl=pexels-binyaminmellish-106399.jpg&fm=jpg'></a>");
	pw.close();
	}
	
}
