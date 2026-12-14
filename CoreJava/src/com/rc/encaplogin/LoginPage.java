package com.rc.encaplogin;

public class LoginPage {
      private String email;
      private String password;
      
      public String getEmail() {
    	  return this.email;
      }
      
      public void setEmail(String email) {
    	  if(email.endsWith("@gmail.com")) {
    		  System.out.println("valid email");
    	  }
    	  else System.out.println("invalid ");
    	 
    	  System.out.println("email updated");
      }
      
      public void setPassWord(String password) {
    	  if(password.length()>=8) {
    		  System.out.println("valid password");
    	  }
    	  this.password=password;
    	  
    	  System.out.println("password updated");
      }
}
