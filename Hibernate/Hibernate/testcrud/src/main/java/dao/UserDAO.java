package com.test.testcrud.util;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import com.test.testcrud.model.User;
import com.test.testcrud.util.DatabaseConnection;

public class UserDAO {
     public static User get(int id) {
    	 User user = null;
    	 try(Connection con = DatabaseConnection.getConnection();){
    		 String sql = "select id,name,email from user where id = ?";
    		 PreparedStatement ps = con.prepareStatement(sql,ResultSet.TYPE_FORWARD_ONLY);
    		 ps.setInt(1,id);
    		 ResultSet rs = ps.executeQuery();
    		 if(rs.next()) {
    			 int.userId = rs.getInt(1);
    			 String name = rs.getString(2);
    			 String email = rs.getString(3);
    			 user = new User();
    			 user.setId(userId);
    			 user.setName(name);
    			 user.setEmail(email);
    		 }
    	 }
     }
}
