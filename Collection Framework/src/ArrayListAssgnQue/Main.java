package ArrayListAssgnQue;

import java.util.ArrayList;
import java.util.Iterator;

public class Main {
        public static void main(String[] args) {
			ArrayList<Product> list=new ArrayList<Product>();
			      Product p1= new Mobile(01, "oppo f11", 2, "black", "oppo");
			      Product p2= new Mobile(02, "samsung s ultra", 5, "black", "samsung");
			      Product p3= new Laptop(03, "HP Pavallion", 10, 6);
			      Product p4= new Tablet(04, "samsung tab", 10, 21);
			      list.add(p1);
			      list.add(p2);
			      list.add(p3);
			      list.add(p4);
			      Iterator itr=list.iterator();
			      
			      while(itr.hasNext()) {
			    	  Product p=(Product)itr.next();
			    	  System.out.println(p.pid+" "+p.pname+" "+p.qnty );
			      }
		}
}
