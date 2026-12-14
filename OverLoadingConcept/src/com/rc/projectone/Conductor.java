package com.rc.projectone;

public class Conductor {
      String cname;
       
      Conductor(String cname){
    	  this.cname=cname;
      }
       public Ticket issueTkt(String from, String to){
    	      Ticket t=new Ticket(from, to);
    	      return t;
      }
}
