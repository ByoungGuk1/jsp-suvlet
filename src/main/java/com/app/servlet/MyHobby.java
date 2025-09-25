package com.app.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class MyHobby extends HttpServlet{
	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		req.setCharacterEncoding("UTF-8");
		resp.setContentType("text/html; charset=utf-8;");
		
		ArrayList<String> hobbies = new ArrayList<>();
		
		PrintWriter out = resp.getWriter();

//		while(true) {
//			String[] data = null;
//			if((data = req.getParameterValues("myHobbies")) != null) {
//				hobby.add(data);
//				System.out.println(hobby);
//			} else {
//				break;
//			}
//		}
		
		for(String hobby : hobbies) {
			out.println("취미는 \'" + hobby + "\'입니다");			
		}
		
		out.close();
	}
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
		doGet(req, resp);
	}
}
