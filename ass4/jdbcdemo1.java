package ass4;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class mysql {
	
	public static void main(String[] args) {
		String url="jdbc:mysql://localhost:3306/animal_database";
		String user="root";
		String pwd="#1234";
		
		Connection con;
		try {
			con = DriverManager.getConnection(url,user,pwd);
			Statement st=con.createStatement();
		ResultSet rs =st.executeQuery("Select * from animal_tbl");
		    while(rs.next())
		    {
		    	System.out.println(rs.getString("name"));
		    }
		    
			
//			st.executeUpdate("INSERT into emp_tbl(id,name,dept,salary) values(105,'rock','finance',30000)");
//			st.executeUpdate("update emp_tbl set salary=20000 where id=102");
	} catch (SQLException e) {
		
			e.printStackTrace();
		}
	}

}