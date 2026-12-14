package com.rc.custom3;

public class ValidatePage {

	String username="shub";
	String password="shub@123";
	public void validate(String username, String password)   throws UserNameInvalidException, PasswordInvalidException{
		if(username.equals(this.username)) {
			System.out.println("valid username");
		}else {
			throw new UserNameInvalidException("invlid username");
		}
	    
	   if( password.equals(this.password)) {
		   System.out.println("valid password");
	   }else {
			throw new PasswordInvalidException("invlid password");
		}
		
	}

}
