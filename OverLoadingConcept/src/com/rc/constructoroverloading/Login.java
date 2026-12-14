package com.rc.constructoroverloading;

public class Login {
	String userName;
	String password;
	long mobileNo;
	String email;
	int otp;
	
	public Login(String userName, String password) {
		
	}
	
	public Login(String email, int otp) {
	
	}
	
//    public Login(long mobileNo, int otp ) {
//		
//	}
	public Login(String userName) {
		
	}
	
	public void displayDetails(){
		System.out.println("username: "+this.userName);
		System.out.println("password: "+this.password);
		System.out.println("mobNo: "+this.mobileNo);
		System.out.println("email: "+this.email);
//		System.out.println("otp: "+this.otp);
	}
    public static void main(String[] args) {
		Login l1 = new Login("Shub@1234", "Shub123");
//		Login l2 = new Login("svkShubham9142@gmail.com", 1234);
//		Login l3 = new Login(9142015610, 6710);
//		Login l4 = new Login("Shub@1234");
	
         l1.displayDetails();
//         l2.displayDetails();
//         l4.displayDetails();
         
    }
    
}
