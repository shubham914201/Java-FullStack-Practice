package ArrayList;

import java.util.ArrayList;

public class Program2 {
     public static void main(String[] args) {
		ArrayList a1=new ArrayList();
		        a1.add(10.2);
		        a1.add(20.3);
		        a1.add(30.4);
		        a1.add(30.5);
		        System.out.println(a1);
		        System.out.println(a1.size());
		        
	   ArrayList a2=new ArrayList();
	      a2.add(10);
	      a2.add(20);
	      
	      a2.add(30);
	      a2.add(40);
	      a2.addAll(a1);
	   System.out.println(a2);
	   System.out.println(a2.size());    
	}
}
