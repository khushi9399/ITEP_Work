package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class RemoveStudent {
	public static void delete() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the roll_no of student whom you want to delete: ");
		int roll = sc.nextInt();
		sc.nextLine();
		
		try (Connection con = GetConnection.getConnection();){
			String sql = "delete from student where roll_no = ?";
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setInt(1, roll);
			
			int x = ps.executeUpdate();
			if(x!=0) {
				System.out.println("Student deleted successfully!");
			}else System.out.println("Student not delete");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
