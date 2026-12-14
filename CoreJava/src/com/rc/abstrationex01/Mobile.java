package com.rc.abstrationex01;
public class Mobile {
      int ram;
      int strag;
     Mobile(String brand, double price,int ram, int strag){
    	 super();
    	 this.ram=ram;
    	 this.strag=strag;
     }
     
     public void buyProduct() {
     	System.out.println("buy mobile with ram:"+this.ram+" and storage: "+this.strag);
     }
}
