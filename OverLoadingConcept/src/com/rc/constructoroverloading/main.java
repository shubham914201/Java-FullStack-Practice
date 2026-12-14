package com.rc.constructoroverloading;

public class main {

	public static void main(String args[]) {
		Cnductor c1=new Cnductor("Suresh");
    	Passenger p1= new Passenger("Ramesh");
    	c1.issuingTicket(p1);
//    	Tkt t1=new Tkt("Ticket");
//    	System.out.println("Conductor "+c1.c+ " issuing a "+t1.tkt+ " to the passenger"+p1.p);
    	Cnductor c2=new Cnductor("Manoj");
    	Passenger p2= new Passenger("Shubham");
    	c2.issuingTicket(p2);
	}
}
