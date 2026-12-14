package ArrayList;

import java.util.ArrayList;
import java.util.Iterator;

public class Program4 {
     public static void main(String[] args) {
		ArrayList a1=new ArrayList();
		
		a1.add(10);
		a1.add(20);
		a1.add(30);
		
//		System.out.println(a1.remove(a1.indexOf(10)));
//		System.out.println(a1.remove((Object)10));
		
		Iterator itr=a1.iterator();
//	    System.out.println(itr.next());
//	    System.out.println(itr.next());
//	    System.out.println(itr.next());
	    
	    while(itr.hasNext()) {
	    	System.out.println(itr.next());
	    	System.out.println(itr.next());
	    	System.out.println(itr.next());
	    }
	}
}
