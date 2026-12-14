package TreeSet;

import java.util.TreeSet;

public class Program1 {
      public static void main(String[] args) {
		
    	  TreeSet t1=new TreeSet();
    	  
    	  t1.add(60);
    	  t1.add(7);
    	  t1.add(12);
    	  t1.add(4);
    	  t1.add(12);
    	  t1.add(9);
    	  t1.add();
    	  t1.add(t1);
    	  System.out.println(t1);
    	  System.out.println(t1.reversed());
	}
}
