package com.rc.propertyfile2;

import java.util.Properties;
import java.io.FileReader;
import java.sql.Connection;
import java.sql.DriverManager;
public class ReadAllData {
   public static void main(String[] args) {
	   
       Connection con =null;
	   Properties pro= new Properties();
		
		try {
			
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
}
