package com.rc.generics;

import java.util.ArrayList;
import java.util.Iterator;

public class Mobile {
	
	  String brand;
	  double price;
	  String color;
	  
	  public Mobile(String brand,
	  double price,
	  String color) {
		  this.brand=brand;
		  this.price=price;
		  this.color=color;
	  }
     public static void main(String[] args) {
		ArrayList<Mobile> mob=new ArrayList<>();
		mob.add(new Mobile("vivo",20000.0,"white"));
		mob.add(new Mobile("oppo",30000.0,"dark pink"));
		mob.add(new Mobile("realme",21000.0,"pink"));
		mob.add(new Mobile("iphone",100000.0,"light pink"));
		mob.add(new Mobile("nothing",30000.0,"mate black"));
		
//		System.out.println(mob);
		
		for(Mobile m:mob) {
			System.out.println(m.brand+ " "+m.price);
		}
		for(Mobile m:mob) {
			System.out.println(m.brand+ " "+m.price);
		}
		Iterator<Mobile> i=mob.iterator();
		while(i.hasNext()) {
			Mobile m =i.next();
			System.out.println(m.brand+" "+m.price);
		}
	}
	@Override
	public String toString() {
		return "Mobile [brand=" + this.brand + ", price=" + price + ", color=" + color + "]";
	}
}
