package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateStudent {
	public static void update() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the roll_no of student whom you want to update: ");
		int roll_no = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter student name: ");
		String name = sc.nextLine();
		
		System.out.println("Enter student batch number: ");
		int batch_no = sc.nextInt();
		sc.nextLine();
		
		System.out.println("Enter college: ");
		String college = sc.nextLine();
		
		System.out.println("Enter mobile number: ");
		String mobile = sc.nextLine();

		
		try (Connection con = GetConnection.getConnection();){
			String sql = "update student set name = ?, batch_no = ?, college = ?, mobile = ? where roll_no = ?";
			PreparedStatement ps = con.prepareStatement(sql);
			ps.setString(1, name);
			ps.setInt(2, batch_no);
			ps.setString(3, college);
			ps.setString(4, mobile);
			ps.setInt(5, roll_no);
			
			int x = ps.executeUpdate();
			if(x!=0) {
				System.out.println("Student updated successfully!");
			}else System.out.println("Student not updated");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
