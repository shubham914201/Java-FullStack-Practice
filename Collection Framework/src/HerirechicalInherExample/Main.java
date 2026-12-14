package HerirechicalInherExample;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.ListIterator;

public class Main {
       public static void main(String[] args) {
		ArrayList<Product> prods=new ArrayList<Product>();
		
		       prods.add(new Mobile(01,"Oppo",6,128));
		       prods.add(new Mobile(02,"Vivo",8,256));
		       prods.add(new Mobile(03,"samsung",12, 256));
		       prods.add(new Watch(06,"Titan","Analog","12:00 pm"));
		       prods.add(new Watch(04,"Sonata","Analog","1:00 pm"));
		       prods.add(new Watch(05,"FastTrack","digital","9:00 pm"));
		         
		       Collections.sort(prods);
		       
		       Iterator<Product> itr=prods.iterator();
		       
		       while(itr.hasNext()) {
		    	     Product p=itr.next();
		    	   System.out.println(p);
		    	   if(p instanceof Mobile) {
		    	    	 Mobile m=(Mobile)p;
		    	    	 m.buyProduct();
		    	    	 m.call();
		    	    	 
		    	     }
		    	     if(p instanceof Watch) {
		    	    	 Watch w=(Watch)p;
		    	    	 w.buyProduct();
		    	    	 w.displayTime();
		    	     }
		    	   
		    	     System.out.println();
		       }
		     
	}
}
