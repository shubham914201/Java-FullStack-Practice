package ArrayList;

import java.util.ArrayList;

public class Program1 {
      public static void main(String[] args) {
		ArrayList a1=new ArrayList();
		
		         a1.add(10);
		         a1.add(20);
		         a1.add(25.5);
		         a1.add(25.5);
		         a1.add(null);
		         
		         a1.add(2,250);
		         a1.set(3,300);
		         
		         System.out.println(a1.size());
		         System.out.println(a1);
	}
}
