package com.rc.collablestatement2;
	import java.sql.CallableStatement;
	import java.sql.Connection;
	import java.sql.DriverManager;
	import java.util.Scanner;

	public class DeleteData {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        try {
	            Class.forName("com.mysql.cj.jdbc.Driver");

	            Connection con = DriverManager.getConnection(
	                    "jdbc:mysql://localhost:3306/collable_statement",
	                    "root",
	                    "root");   // Replace with your MySQL password

	            CallableStatement cs =
	                    con.prepareCall("{call deleteData(?)}");

	            System.out.print("Enter Product ID to delete: ");
	            int id = sc.nextInt();

	            cs.setInt(1, id);

	            int rows = cs.executeUpdate();

	            if (rows > 0) {
	                System.out.println("Record Deleted Successfully");
	            } else {
	                System.out.println("Record Not Found");
	            }

	            cs.close();
	            con.close();
	            sc.close();

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	}
