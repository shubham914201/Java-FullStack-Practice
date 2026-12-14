package com.rc.custom3;

import java.util.Scanner;

public class Login {
       public static void main(String[] args) throws Exception {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter username: ");
		String username=sc.next();
		
		System.out.println("Enter password: ");
		String password=sc.next();
		
		ValidatePage vp=new ValidatePage();
		try {
			vp.validate(username, password);
		}catch(UserNameInvalidException e) {
			System.out.println(e.getMessage());
		}
		catch(PasswordInvalidException e) {
			System.out.println(e.getMessage());
		}
		finally {
			System.out.println("validated");
		}
	}
}
