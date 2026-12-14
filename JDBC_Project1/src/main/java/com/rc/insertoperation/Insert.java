package com.rc.insertoperation;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;
public class Insert {

	

	    public static void main(String[] args) throws ClassNotFoundException{

	    	 Connection con=null;
	    	 Statement stm=null;
	    	 
	    	 try {
	        // Load MySQL JDBC Driver
	        Class.forName("com.mysql.cj.jdbc.Driver");
	          
	        // step2: establish the connection
	        String url="jdbc:mysql://localhost:3306/b67_student_db";  
	        con=DriverManager.getConnection(url,"root","root");
	        
	        //step 3: create statement
	        stm=con.createStatement();
	        
	        //step 4:   execute the query and process the result
	       String query= "insert into student_details values(01,'abhi',75,22,'abhi@1234','blr')";
	        int rs=stm.executeUpdate(query);
	        
	           if(rs>0) {
	        	   System.out.println("value inserted");
	           }else {
	        	   System.out.println("value not inserted");
	    	 }
	    	 }catch(Exception e) {
	    		 e.printStackTrace();
	    	 }
	    	 
	    	 finally {
	    		 try {
	    			 con.close();
	    			 stm.close();
	    		 }catch(Exception e){
	    			 System.out.println("connection is not closed");
	    		 }
	    	 }

	}
	}
