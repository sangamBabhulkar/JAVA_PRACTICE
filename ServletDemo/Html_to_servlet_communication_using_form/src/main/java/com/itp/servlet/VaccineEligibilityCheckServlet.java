package com.itp.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class VaccineEligibilityCheckServlet extends HttpServlet {
	@Override
	public void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	    // get PrintWriter
	    PrintWriter pw=res.getWriter();
	    //set response conten type
	    res.setContentType("text/html");
	    //read form form data (req parameter vlaues)
	    String name=req.getParameter("pname");
	    int age=Integer.parseInt(req.getParameter("page"));
	    String addrs=req.getParameter("paddrs");
	    //write b.logic (request procesing logic)
	    if(age<18)
	      pw.println("<h1 style='color:red;text-align:center'>Mr/Miss/Mirss."+name+" U r not elgible for Corona Vaccination</h1>");
	    else
	      pw.println("<h1 style='color:green;text-align:center'>Mr/Miss/Mirss."+name+" U r elgible for Corona Vaccination, Make it happen </h1>");

	    //add home hyperlink (graphical hyperlink)
	    pw.println("<a href='http://localhost:8082/Html_to_servlet_communication_using_form/page.html'><img src='https://images.pexels.com/photos/106399/pexels-photo-106399.jpeg?cs=srgb&dl=pexels-binyaminmellish-106399.jpg&fm=jpg' height=200px; width=200px></a>");

	    //close stream
	    pw.close();
	}//doGet(-,-)

}
