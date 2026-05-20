package com.info.crudweb.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.io.PrintWriter;

import com.info.crudweb.dao.AdminDAO;
import com.info.crudweb.model.Admin;

//@WebServlet("/Login2Servlet")
public class Login2Servlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

    public Login2Servlet() {
        super();
        // TODO Auto-generated constructor stub
    }


	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		System.out.println("Login Servlet Called....");
		String email = request.getParameter("email");
		String password = request.getParameter("password");
//		System.out.println(email + "  "+ password);
		
		Admin admin = new Admin();
		admin.setEmail(email);
		admin.setPassword(password);
		
		PrintWriter out = response.getWriter();
		
		if(AdminDAO.authenticate(admin)) {
			  response.sendRedirect("dashboard.html");
		}
		else {
			out.print("Error");
		}
	}
	}
		
//	    if(AdminDAO.authenticate(admin)) {
//	    	HttpSession session =  request.getSession();
//	    	session.setAttribute("currentUserEmail", email);
//	    	session.setAttribute("isLoggedIn", true);
//	    	response.sendRedirect("dashboard.html");
//	    }
//	    else {
//	    	out.print("Login Failed | Something wrong..");
//	    }
//	}
	

//}
