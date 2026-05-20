package com.info.crudweb.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.info.crudweb.dao.ProductDAO;
import com.info.crudweb.model.Product;

//@WebServlet("/AddProductServlet")
public class AddProductServlet extends HttpServlet {

    public AddProductServlet() {
        super();

    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		 String title = request.getParameter("title");
  	     String price = request.getParameter("price");
		 String brand = request.getParameter("brand");
	     
		 Product p = new Product();
		 p.setTitle(title);
		 p.setPrice(Integer.parseInt(price));
		 p.setBrand(brand);
		 
		 if(ProductDAO.persist(p)) {
		    System.out.println("Product added successfull");
			response.sendRedirect("add_product.html");
		 }
		
		 else {
			 response.sendRedirect("error");
		 }
	}

}
