package com.rc.preparedstatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;
public class CreateTable {
		static Connection con=null;
		static Statement stm=null;
	    public static void main(String[] args) {
	    	
	    	try {
	    	// load driver
			Class.forName("com.mysql.cj.jdbc.Driver");
			
	        //  estb conn		
			String url="jdbc:mysql://localhost:3306/b67_database";
			con=DriverManager.getConnection(url,"root","root");
			
			//  
			String query =
				    "CREATE TABLE mobile_details ("
				    	    + "id INT PRIMARY KEY, "
				    	    + "brand VARCHAR(45), "
				    	    + "color VARCHAR(15), "
				    	    + "price DOUBLE(10,2)"
				    	    + ")";
			
			stm=con.createStatement();
			
			int res=stm.executeUpdate(query);
			
			if(res==0) {
				System.out.println("table created");
	    	}else {
	    		System.out.println("not ctreated");
	    	}
			
	    	}
			catch(Exception e) {
	    		e.printStackTrace();
	    	}
	    	
	    	finally {
	    		try {
	    			
	    			
	    			con.close();
	    			stm.close();
	    		}catch(Exception e) {
	    			e.printStackTrace();
	    		}
	    	}
		}
	}

