package com.rc.custom;

public class AgeInvalidException extends RuntimeException{
     private String message;
     
     public AgeInvalidException(String message) {
    	 this.message=message;
     }
     
     @Override
     public String getMessage() {
    	 return this.message;
     }
}
