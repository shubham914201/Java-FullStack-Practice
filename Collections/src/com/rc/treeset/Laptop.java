package com.rc.treeset;

public class Laptop l {
	
	  String brand;
      int sno;
      int ram;
      public Laptop(String brand, int sno, int ram) {
		super();
		this.brand = brand;
		this.sno = sno;
		this.ram = ram;
	}
	public int compareTo(Laptop l) {
		return this.sno-l.sno;
	}
	@Override
	public String toString() {
		return "Laptop [brand=" + brand + ", sno=" + sno + ", ram=" + ram + "]";
	}
}
