package javaProj;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class sample {
	public static void main(String[] args) throws SQLException {
		System.out.println("Hello World, Welcome to the world of java.");
		
		String url="jdbc:postgresql://localhost:5432/testDB";
		String username="postgres";
		String password="root";
		
		//connection
		Connection conn=DriverManager.getConnection(url,username,password);
		
		//create statement
		Statement stmt=conn.createStatement();
		
		//SQL Query
		String sql="SELECT emp_name from emp where emp_id='10'";
		
		//Execute Query
		ResultSet rs=stmt.executeQuery(sql);
		
		//Fetch Data
		while(rs.next()) {
			System.out.println(rs.getString("emp_name"));
		}
		
	}
}
