package com.rc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class MainClass {
	
	static Connection con=null;
	static PreparedStatement stm=null;
	static ResultSet rs=null;
    public static void main(String[] args) {
    	
    	try {
    	// load driver
		Class.forName("com.mysql.cj.jdbc.Driver");
		
        //  estb conn		
		String url="jdbc:mysql://localhost:3306/b67_database";
		con=DriverManager.getConnection(url,"root","root");
		
		//  
		String query="insert into mobile_details value(?,?,?,?)";
		
		Mobile m1=new Mobile(101,"sumsung","black",30000.0);
		Mobile m2=new Mobile(102,"Realme Gt","blue",25000.0);
		Mobile m3=new Mobile(103,"Iphone","silver", 80000.0);
		
		stm=con.prepareStatement(query);
		stm.setInt(1,m1.getId());
		stm.setString(2,m1.getBrand());
		stm.setString(3,m1.getColor());
		stm.setDouble(4,m1.getPrice());
		
		stm.addBatch();
		
		stm.setInt(1,m2.getId());
		stm.setString(2,m2.getBrand());
		stm.setString(3,m2.getColor());
		stm.setDouble(4,m2.getPrice());
		
		stm.addBatch();
		
		stm.setInt(1,m3.getId());
		stm.setString(2,m3.getBrand());
		stm.setString(3,m3.getColor());
		stm.setDouble(4,m3.getPrice());
		
		stm.addBatch();
		
		 // Execute Batch
        int[] result = stm.executeBatch();

        System.out.println("Rows Inserted : " + result.length);

        // Clear Batch (Optional)
        stm.clearBatch();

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