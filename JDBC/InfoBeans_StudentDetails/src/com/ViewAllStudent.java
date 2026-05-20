package com;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
public class ViewAllStudent {
	public static void listOFStudents() {
		
		try (Connection con = GetConnection.getConnection();){
			String sql = "select * from student";
			PreparedStatement ps = con.prepareStatement(sql);
			
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				int roll_no = rs.getInt("roll_no");
				String name = rs.getString("name");
				int batch_no = rs.getInt("batch_no");
				String college = rs.getString("college");
				String mobile = rs.getString("mobile");
				
				System.out.printf("Roll_no : %d\nName: %s\nBatch: %d batch_no\nCollege: %s\nMobile: %s\n\n",roll_no,name,batch_no,college,mobile);
			}
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
}
}
