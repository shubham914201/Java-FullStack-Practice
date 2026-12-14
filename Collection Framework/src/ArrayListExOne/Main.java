package ArrayListExOne;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class Main {
      public static void main(String[] args) {
		ArrayList<Shop> a1=new ArrayList();
		
		 a1.add(new Shop(101,"vivo edge", "mobile"));
		 a1.add(new Shop(103,"aivo edge", "mobile"));
		 a1.add(new Shop(102,"bivo edge", "mobile"));
		 a1.add(new Shop(105,"divo edge", "mobile"));
		 a1.add(new Shop(104,"civo edge", "mobile"));
		 
		 Comparator<Shop> sort =(s1, s2) -> s1.id.compareTo(s2.id);
		 
		 Collections.sort(a1,sort);
//		 Collections.sort(a1,(s1,s2)-> s1.name.compareTo(s2.name));
		 Iterator<Shop> itr =a1.iterator();
		 
		 while(itr.hasNext()) {
			 System.out.println(itr.next());
		 }
	}
}
