package com.rc.constructoroverloading;

public class Cnductor {
	    String c;
	 
	    public Cnductor  (String c) {
	    	this.c=c;
	    }
	    void issuingTicket(Passenger p1)
	    {
	    	System.out.println(c+" Issuing Ticket to the "+p1.p);
	    }
}
