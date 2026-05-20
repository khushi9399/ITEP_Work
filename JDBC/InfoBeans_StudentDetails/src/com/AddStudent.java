package com;

import java.sql.Connection;
import java.util.Scanner;
import java.sql.PreparedStatement;

public class AddStudent {
	public static void add() {
	
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Student Name");
		String name = sc.nextLine();
		
		System.out.println("Enter Student Batch_no");
		int batch_no = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter Student College Name");
		String college = sc.nextLine();
		
		System.out.println("Enter Student Contact No.");
		String mobile = sc.nextLine();
		
	try(Connection con = GetConnection.getConnection();) {   //we use try with resource for releasing resource	
		String sql = "insert into student(name,batch_no,college,mobile) values(?,?,?,?)";
		PreparedStatement ps = con.prepareStatement(sql);
		
		   ps.setString(1, name);
		   ps.setInt(2, batch_no);
		   ps.setString(3, college);
		   ps.setString(4, mobile);
		   
		   int x = ps.executeUpdate();
		   if(x!=0) {
			 System.out.println("Student Added Successfully");
		   }
		   else{
			 System.out.println("Student added");
		   }
	 }
	 catch(Exception e) {
		 e.printStackTrace();
	 }

 }
}
