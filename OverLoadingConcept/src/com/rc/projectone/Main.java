package com.rc.projectone;

import com.rc.constructoroverloading.main;

public class Main {
    public static void main(String[] args) {
    	Passenger p=new Passenger("Suresh");
		Conductor c=new Conductor("Ramesh");

//		 Ticket tk=new Ticket();
        
		Ticket t=c.issueTkt("Vijaynagar", "BTM");
		
		p.getTicket(t);
	}
}
