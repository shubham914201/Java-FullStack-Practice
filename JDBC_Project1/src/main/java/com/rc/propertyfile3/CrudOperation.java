package com.rc.propertyfile3;

import java.io.FileReader;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.ResultSet;
import java.sql.DriverManager;
import java.util.Properties;
public class CrudOperation {
	    static Connection con;
	    static Statement stm;
	    static ResultSet rs;
	    static Properties pro;
	   
	   public static void loadAndGetConnection(){
		        
		   try {
			    Properties pro= new Properties();
				FileReader fr=new FileReader("src/main/config.properties");
				
				 pro.load(fr);
				 
				 pro.setProperty("user", pro.getProperty("username"));
				 pro.setProperty("password",pro.getProperty("password"));
				 
				 String driver=pro.getProperty("driver");
				 Class.forName(driver);
				 String url=pro.getProperty("url");
				 
				 con=DriverManager.getConnection(url,pro);
				 
				 System.out.println("driver loaded and registered and connected successfully");	 
				
			}catch(Exception e) {
				e.printStackTrace();
			}
	     }
	   
	   public static void fetchData() {
		   try {
			   stm =con.createStatement();
			   
			   String query="Select * from student_details";
			   
			   rs =stm.executeQuery(query);
			   
			   while(rs.next()) {
				   System.out.println("Student Id : "+rs.getInt(1) );
				   System.out.println("Student Id : "+rs.getString(2) );
				   System.out.println("Student Id : "+rs.getDouble(3) );
			   }
		   }catch(Exception e) {
			   e.printStackTrace();
		   }
	   }
	   
	   public static void closeConnection() {
		   try {
			   if(rs!=null)
				   rs.close();
			   
			   if(con!=null)
				   con.close();
			   
			   if(stm!=null)
				   stm.close();
		   }catch(Exception e) {
			   e.printStackTrace();
		   }
	   }
	   
	   
}
