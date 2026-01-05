package com.itp.servlet1;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class WishMessageServlet1 extends HttpServlet{

	
	@Override
	public void service(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
	    //get PrintWriter

	    PrintWriter pw=res.getWriter();
	    // set response content type
	    res.setContentType("text/html");
	    //write b.logic to gernate the Wish Message
	    LocalDateTime ldt=LocalDateTime.now(); // give current date and time
	    int hour=ldt.getHour(); //gives current hour of the day 0 to 23
	    pw.println("<h1 style='color:red;text-align:center'>"+ldt.toString()+"</h1>");
	    if(hour<12)
	        pw.println("<h1 style='color:orange;text-align:center'>Breakfast Time </h1>");
	    else if(hour<16)
	        pw.println("<h1 style='color:green;text-align:center'>Lunch Time </h1>");
	    else if(hour<20)
	        pw.println("<h1 style='color:pink;text-align:center'>Snacks Time</h1>");
	    else
	        pw.println("<h1 style='color:red;text-align:center'>Dinner Time</h1>");

	    //add home hyperlink
	    pw.println("<br> <a href='http://localhost:8082/Html_Servlet_Communication_Using_Link_Food/page1.html'>home</a>");
	}

	
	
	
}
