package com.itp.servlet;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Arrays;

/**
 * Servlet implementation class TestInputs
 */
@WebServlet("/Test_Input")
public final class TestInputs extends HttpServlet {
	private static final long serialVersionUID = 1L;
       

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		response.setContentType("text/html");
		
		PrintWriter pw = response.getWriter();
		pw.println("<h5>Hello, " + request.getParameter("username")+"</h5>");
		pw.println("<h5> fav color, "+ Arrays.toString(request.getParameterValues("color"))+"</h5>");
		pw.println("<h5> password, "+ Integer.parseInt(request.getParameter("password"))+"</h5>");
		pw.println("<h5> choose Gender, "+request.getParameter("gender")+"</h5>");
		pw.println("<h5> choose browser, "+request.getParameter("browser")+"</h5>");
		pw.println("<h5> submit button, "+request.getParameter("submit")+"</h5>");
	}

}
