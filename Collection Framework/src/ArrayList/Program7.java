package ArrayList;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Program7 {
  public static void main(String[] args) {
	  ArrayList list=new ArrayList();
		list.add("mumbai");
		list.add("goa");
		list.add("bengaluru");
		list.add("patna");
		list.add("bs city");
		
		ListIterator ltr=list.listIterator();
		
		try {
		while(ltr.hasNext()) {
			
			System.out.println(ltr.previous());
			list.add(10);
			
		}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
    
		
     /*  Iterator itr=list.iterator();
		
		try {
		while(itr.hasNext()) {
			System.out.println(itr.next());
			list.add(10);
		}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		*/
		
         
		
	/*	try {
		for(Object o:list){
			System.out.println(o);
			list.add(10);
		}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
	*/
		
//		for(int i=0;i<list.size();i++) {
//			System.out.println(list.get(i));
//			list.add(10);
//		}  
		
//		for loops not throw exception
}
}
