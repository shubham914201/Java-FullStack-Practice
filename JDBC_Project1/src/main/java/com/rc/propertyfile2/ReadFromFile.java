package com.rc.propertyfile2;

import java.io.FileReader;
import java.util.Properties;

public class ReadFromFile {
public static void main(String[] args) {
	Properties pro= new Properties();
	
	try {
		
		 FileReader fr=new FileReader("src/main/config.properties");
		 
		 pro.load(fr);
		 
		 String driver=pro.getProperty("driver");
		 
		 Class.forName(driver);
		 System.out.println("driver loaded..");
		
	}catch(Exception e){
		e.printStackTrace();
	}
}
}
