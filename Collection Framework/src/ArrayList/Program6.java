package ArrayList;

import java.util.ArrayList;
import java.util.ListIterator;
public class Program6 {
      public static void main(String[] args) {
		ArrayList list=new ArrayList();
		list.add("mumbai");
		list.add("goa");
		list.add("bengaluru");
		list.add("patna");
		list.add("bs city");
		
		ListIterator ltr=list.listIterator();
		
		while(ltr.hasNext()) {
			System.out.print(ltr.next()+" ");
		}
		  System.out.println();
		while(ltr.hasPrevious()) {
			System.out.print(ltr.previous()+" ");
		}
		
	}
}
