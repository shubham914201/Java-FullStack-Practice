package com.rc.collablestatement2;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;

public class InsertData{

	    public static void main(String[] args) {

	        Connection con = null;
	        CallableStatement stm = null;

	        try {

	            Class.forName("com.mysql.cj.jdbc.Driver");

	            String url = "jdbc:mysql://localhost:3306/collable_statement";
	            con = DriverManager.getConnection(url, "root", "root");

	            stm = con.prepareCall("{call insertData(?,?,?,?)}");

	            stm.setInt(1, 104);
	            stm.setString(2, "Laptop1");
	            stm.setDouble(3, 55000);
	            stm.setInt(4, 5);

	            int result = stm.executeUpdate();

	            if (result > 0) {
	                System.out.println("Data Inserted Successfully");
	            } else {
	                System.out.println("Data Not Inserted");
	            }

	        } catch (Exception e) {
	            e.printStackTrace();
	        } finally {

	            try {
	                if (stm != null)
	                    stm.close();
	                if (con != null)
	                    con.close();
	            } catch (Exception e) {
	                e.printStackTrace();
	            }
	        }
	    }
	}