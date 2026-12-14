package com.rc.projectone;

public class Passenger {
    String pname;
    
    Passenger(String pname){
    	this.pname=pname;
    }
    
    public void getTicket(Ticket t) {
    	System.out.println("Passenger is travelling from: "+t.from+" to "+t.to);
    }
}
