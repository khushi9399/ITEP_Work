package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SearchStudent {
	public static void search() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter here the roll_no whom you want to search: ");
		int roll = sc.nextInt();
		sc.nextLine();
		
		try (Connection con = GetConnection.getConnection();){
			String sql = "select * from student where roll_no = ?";
			PreparedStatement ps = con.prepareStatement(sql);
			
			ps.setInt(1, roll);
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int roll_no = rs.getInt("roll_no");
				String name = rs.getString("name");
				int batch_no = rs.getInt("batch_no");
				String college = rs.getString("college");
				String mobile = rs.getString("mobile");
				
				System.out.printf("Roll : %d\nName: %s\nBatch: %d batch\nCollege: %s\nMobile: %s",roll_no,name,batch_no,college,mobile);
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	}
}
