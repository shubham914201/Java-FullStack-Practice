package com.rc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;
public class UpdateData {
	    public static void main(String[] args) {
	    	
	    	Scanner sc=new Scanner(System.in);
			Connection con=null;
			PreparedStatement stm = null;
			ResultSet rs=null;
			
			try{
			Class.forName("com.mysql.cj.jdbc.Driver");
			
			String url="jdbc:mysql://localhost:3306/b67_database";
			
			con=DriverManager.getConnection(url,"root","root");
			
			

			String query = "UPDATE mobile_details SET color=? WHERE id=?";

			stm = con.prepareStatement(query);

			System.out.print("Enter new color: ");
			stm.setString(1, sc.nextLine());

			System.out.print("Enter id: ");
			stm.setInt(2, sc.nextInt());

			int res = stm.executeUpdate();

			if (res > 0) {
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
			
			
	
			
			
			