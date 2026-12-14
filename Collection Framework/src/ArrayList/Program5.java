package ArrayList;

import java.util.ArrayList;
import java.util.Iterator;

public class Program5 {
    public static void main(String[] args) {
		ArrayList  a1=new ArrayList();
		    a1.add("vivo");
		    a1.add("oppo");
		    a1.add("apple");
		    a1.add("realme");
		    a1.add("sumsung");
		    
		    Iterator itr= a1.iterator();
		    
		    while(itr.hasNext()) {
		    	System.out.print(itr.next()+" ");
		    }
		    
		    System.out.println();
		    
		    for(Object o:a1) {
		    	System.out.print(o+" ");
		    }
		    
		    System.out.println();
		    
		    for(int i=0;i<a1.size();i++) {
		    	System.out.print(a1.get(i)+" ");
		    }
	}
}
