package com.app.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		request.setCharacterEncoding("UTF-8");
		response.setContentType("text/html; charset=utf-8;");
		String name = null, age = null;
		int korAge = 0;
		
		PrintWriter out = response.getWriter();
		name = request.getParameter("memberName");
		age= request.getParameter("memberAge");
		korAge = Integer.parseInt(age) - 1;
		out.println("이름 : " + name);
		out.println("<br/>");
		out.println("나이 : " + age);
		out.println("<br/>");
		out.println("만 나이 : " + korAge);
		out.close();
	}
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doGet(request, response);
	}

}
