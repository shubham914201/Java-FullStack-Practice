package com.rc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class UpdatePrice {
        
	public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
	Connection con=null;
	PreparedStatement stm = null;
	ResultSet rs=null;
	
	try{
	Class.forName("com.mysql.cj.jdbc.Driver");
	
	String url="jdbc:mysql://localhost:3306/b67_database";
	
	con=DriverManager.getConnection(url,"root","root");
	
	

	String query = "UPDATE mobile_details SET price=? WHERE id=?";

	stm = con.prepareStatement(query);

	int x=3;
	while(x-->0) {
		System.out.println("enter id:");
		int id=sc.nextInt();
		System.out.println("enter the price of "+id);
		stm.setDouble(1,sc.nextDouble());
		stm.setInt(2, id);
		
		stm.addBatch();
	}
      int [] res=stm.executeBatch();
	if (res.length > 0) {
	    System.out.println("Data updated successfully");
	} else {
	    System.out.println("No record found");
	}
	}catch(Exception e) {
		e.printStackTrace();
	}
	
	finally {
		try {
			System.out.println("updated sucessfully");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	}
}

