package com.rc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;

import java.sql.Statement;

public class FetchData {
    public static void main(String[] args) {
		Connection con=null;
		Statement stm=null;
		ResultSet rs=null;
		
		try{
		Class.forName("com.mysql.cj.jdbc.Driver");
		
		String url="jdbc:mysql://localhost:3306/b67_database";
		
		con=DriverManager.getConnection(url,"root","root");
		
		String query="Select * from mobile_details";
		
		stm=con.prepareStatement(query);
		
		rs=stm.executeQuery(query);
		
		while(rs.next()) {
			
			System.out.println("id: "+rs.getInt(1));
			System.out.println("Brand: "+rs.getString(2));
			System.out.println("Color: "+rs.getString(3));
			System.out.println("Price:"+rs.getDouble(3));
		}
		
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		finally {
			try {
				con.close();
				stm.close();
				rs.close();
			}catch(Exception e) {
				e.printStackTrace();
			}
		}
		
	}
}
