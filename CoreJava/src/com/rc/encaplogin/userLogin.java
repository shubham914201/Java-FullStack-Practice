package com.rc.encaplogin;

public class userLogin {
   public static void main(String[] args) {
	LoginPage lp=new LoginPage();
	lp.setEmail("1234@gamil.com");
	lp.setPassWord("12345678");
	System.out.println(lp.getEmail());
}
}
