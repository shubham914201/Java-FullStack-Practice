package com.rc.encapexample2;

public class Main {
    public static void main(String[] args) {
		EcommerceApp app=new EcommerceApp();
		
		app.setOrderItm();
	    System.out.println(app.getOrderItm());
//	    app.getPaymentStatus();
    	app.getOrderStatus();
		
	}
}
