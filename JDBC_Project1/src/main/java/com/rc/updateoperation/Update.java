package com.rc.updateoperation;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Connection;
public class Update {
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
		       String query= "update student_details set sname='raj' where id=1";
		        int rs=stm.executeUpdate(query);
		        
		           if(rs>0) {
		        	   System.out.println("value updated successfully");
		           }else {
		        	   System.out.println("value not updated");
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
