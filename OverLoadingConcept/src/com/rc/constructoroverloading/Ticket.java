package com.rc.constructoroverloading;
public class Ticket {
	String cName;
	String pName;
	public Ticket(String cName,String pName) {
		this.cName=cName;
		this.pName=pName;
	}
	void display() {
		System.out.println("Conductor "+this.cName+" issuing a ticket the passanger "+this.pName);
		
	}
    public static void main(String[] args) {
	Ticket tk1=new Ticket("Suresh","Ramesh");
	tk1.display();
  }
}
