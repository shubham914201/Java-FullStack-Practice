package com.rc.projecttwo;

public class Consumer {
    
	String consumer;
	public Consumer(String consumer){
		this.consumer=consumer;
	}
	
	public void getMilk(Animal a,Quantity q,Product p) {
		System.out.println(a.animal+ " gives "+q.quantity+ " liters of "+p.product+" to the owner "+this.consumer);
	}
}
