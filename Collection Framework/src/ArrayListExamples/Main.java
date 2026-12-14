package ArrayListExamples;

import java.util.ArrayList;
import java.util.Iterator;

public class Main {
    public static void main(String[] args) {
		ArrayList<Mobile> list=new ArrayList<Mobile>();
		
		             list.add(new Mobile("oppo", "black",30000.0));
		             list.add(new Mobile("vivo", "mate black",25000.0));
		             list.add(new Mobile("realme", "light blue",25000.0));
		             list.add(new Mobile("oneplus", "light blue",35000.0));
		             list.add(new Mobile("Iphone", "white",80000.0));
		             
		             Iterator<Mobile> itr=list.iterator();
		             
		             while(itr.hasNext()) {
		            	 Mobile m=itr.next(); 
		            	 System.out.println(m.getBrand()+" "+m.getColor()+" "+m.getPrice());
//		            	 System.out.println(m.brand+" "+m.color+" "+m.price);
		             }
	}
}
