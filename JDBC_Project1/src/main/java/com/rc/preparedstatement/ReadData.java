package com.rc.preparedstatement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class ReadData {
	
	    static Connection con;
        static PreparedStatement stm;
        static ResultSet rs;
     public static void main(String[] args) {
		
    	 Scanner sc=new Scanner(System.in);
    	 try {
        // Load MySQL JDBC Driver
        Class.forName("com.mysql.cj.jdbc.Driver");
          
        // step2: establish the connection
        String url="jdbc:mysql://localhost:3306/b67_student_db";  
        con=DriverManager.getConnection(url,"root","root");
        
        //step 3: create preparedStatement
        String query="select * from student_details where id=?";  //here ? represent placeholder where   
                                       // 1st ? consider as 1 , 2nd as 2,.....
        stm=con.prepareStatement(query);  /*here preparedStatement(sql) has parameter as sql query */
        
        System.out.println("Enter student id: ");
        stm.setInt(1,sc.nextInt());
        
        rs=stm.executeQuery();
        
        while(rs.next()) {
        	
        	System.out.println(rs.getInt(1));
        	System.out.println(rs.getString(2));
        	System.out.println(rs.getDouble(3));
        }
	}catch(Exception e){
		e.printStackTrace();
	}
}
}
