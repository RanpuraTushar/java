package com.jdbcdemo;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcdemo {

	public static void main(String[] args) {
			String url="jdbc:mysql://localhost:3306/emp_database";
			String user="root";
			String pwd="1234";
		try {
			Connection con=DriverManager.getConnection(url,user,pwd);
			Statement st=con.createStatement();
// 			show
			ResultSet rs=st.executeQuery("select * from emp_tbl1");
			while(rs.next())
		{
				System.out.println(rs.getString("name"));
				
			}
				
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}		
	}

}
