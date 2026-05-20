package com.khushi.jdbc;

import java.sql.Connection;
import java.sql.Statement;
import java.util.Scanner;
public class DatabaseExample {

		public static void main(String[] args) {
			try(Connection con = GetConnection.getConnection();) {   //we use try with resource for releasing resource
					Scanner sc = new Scanner(System.in);
					System.out.println("Enter your name");
					String ename = sc.next();
					System.out.println("Enter you salary");
					int esalary = sc.nextInt();
					Statement st = con.createStatement();
					String sql = "insert into employee(name, salary) values ('"+ ename +"','"+ esalary +"')";
					int x = st.executeUpdate(sql);
					if(x!=0) {
						System.out.println("Record inserted");
					}else {
						System.out.println("Record not inserted");
					}
				}catch(Exception e) {
					e.printStackTrace();
				}

			}
	}


