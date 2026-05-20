package com.khushi.jdbc;

import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;

public class UpdateExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		try(Connection con = GetConnection.getConnection();) {
			Scanner sc = new Scanner(System.in);
			System.out.println("enter id of employee which you have to update: ");
			int id = sc.nextInt();
			System.out.println("Enter updated name");
			String ename = sc.next();
			System.out.println("Enter updated salary");
			int esalary = sc.nextInt();
			Statement st = con.createStatement();
			String sql = "update employee set name = '"+ ename +"', salary = "+ esalary + " where id = "+ id;
			int x = st.executeUpdate(sql);
			if(x!=0) {
				System.out.println("Record updated");
			}else {
				System.out.println("Record not updated");
			}
		}catch(Exception e) {
			e.printStackTrace();
		}

	}
}




