package com.demo;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/read")
public class Register extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String id = request.getParameter("id");
		String name = request.getParameter("name");
		String age = request.getParameter("age");
		String email = request.getParameter("email");
		String password = request.getParameter("pwd");
		
		PrintWriter out = response.getWriter();
		out.println("<h1 style='color:red'> do get() method called</h1>");
		out.println("<h2>"+id +"</h2>");
		out.println("<h2>"+name +"</h2>");
		out.println("<h2>"+age +"</h2>");
		out.println("<h2>"+email +"</h2>");
		out.println("<h2>"+password +"</h2>");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String id = request.getParameter("id");
		String name = request.getParameter("name");
		String age = request.getParameter("age");
		String email = request.getParameter("email");
		String password = request.getParameter("pwd");
		
		PrintWriter out = response.getWriter();
		out.println("<h1 style='color:red'> do Post() method called</h1>");
		out.println("<h2>"+id +"</h2>");
		out.println("<h2>"+name +"</h2>");
		out.println("<h2>"+age +"</h2>");
		out.println("<h2>"+email +"</h2>");
		out.println("<h2>"+password +"</h2>");
			
	}

}
