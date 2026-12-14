package com.rc.encapexample2;

import java.util.Scanner;

public class EcommerceApp {
   private int totalItm;
   private boolean orderStatus=false;
   private boolean paymentStatus=false;
   
   public void setOrderItm() {
	   
	   Scanner sc=new Scanner(System.in);
	   System.out.println("enter min 1 itm to placed order");
	   this.totalItm=sc.nextInt();
	   if(this.totalItm>0) {
		  
		   System.out.println("select payment option to continue: ");
		   System.out.print("Enter payment mode (COD, UPI, CARD): ");
//		   
		   sc.nextLine();
	       String mode = sc.nextLine().toUpperCase();
		   switch (mode) {
           case "COD":
//               System.out.println("Order placed successfully via Cash on Delivery.");
               this.orderStatus=true;
               this.paymentStatus=true;
               break;
               
           case "UPI":
               System.out.println("Please open your UPI app to approve the payment request.");
               this.orderStatus=true;
               this.paymentStatus=true;
               break;
               
           case "CARD":
               System.out.println("Redirecting to the secure credit/debit card gateway.");
               this.orderStatus=true;
               this.paymentStatus=true;
               break;
               
           default:
               System.out.println("Invalid payment mode entered. Please try again.");
               break;
       }
	   }
   }
   public int getOrderItm() {
	   System.out.println("no of itm: ");
	   return this.totalItm;
   }
   
   
   public void getPaymentStatus() {
	   this.paymentStatus=paymentStatus;
	   if(this.paymentStatus) {
		   System.out.println("payment successfull");
	       }else {
	       System.out.println("order failed, payment unsuccessfull");
	       }
   }
  
   public void getOrderStatus() {

	   if(this.orderStatus) {
	   System.out.println("order successfully placed");
       }else {
       System.out.println("order failed, you havent added any product.");
       }
   }
  
}
