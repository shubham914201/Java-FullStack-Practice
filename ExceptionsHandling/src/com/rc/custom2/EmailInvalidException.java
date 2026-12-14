package com.rc.custom2;

public class EmailInvalidException extends RuntimeException{
     private String message;
     
     public EmailInvalidException(String message) {
    	 this.message=message;
     }
     
     
	@Override
     public String getMessage() {
    	 return this.message;
     }
}
