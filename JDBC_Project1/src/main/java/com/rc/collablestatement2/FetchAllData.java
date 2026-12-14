package com.rc.collablestatement2;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
public class FetchAllData {
	
	    public static void main(String[] args) {

	        Connection con = null;
	        CallableStatement stm = null;
	        ResultSet rs = null;

	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");

	            String url = "jdbc:mysql://localhost:3306/collable_statement";
	            con = DriverManager.getConnection(url, "root", "root");

	            stm = con.prepareCall("{call fetchProduct()}");

	            rs = stm.executeQuery();

	            while (rs.next()) {
	                System.out.println("Product ID : " + rs.getInt(1));
	                System.out.println("Product Name : " + rs.getString(2));
	                System.out.println("Price : " + rs.getDouble(3));
	                System.out.println("Quantity : " + rs.getInt(4));
	                System.out.println("----------------------------");
	            }

	            rs.close();
	            stm.close();
	            con.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
