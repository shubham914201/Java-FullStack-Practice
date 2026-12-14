package Sort;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class Main2 {
	
	
	public static void main(String[] args) {
	  ArrayList<AC> a1= new ArrayList<>();
	     
	  a1.add(new AC("HItachi", "21 celecius", 5.0));
      a1.add(new AC("Samsung", "11 celcius", 4.0));
      a1.add(new AC("Lg", "10 celcius", 3.0));
      a1.add(new AC("IFB", "11 celcius", 2.0));
      a1.add(new AC("Sansui", "27 celcius", 4.5));
      
      Collections.sort(a1);
      Iterator<AC> acs= a1.iterator();
      
      while(acs.hasNext()) {
    	  System.out.println(acs.next());
      }
      
	}
}
