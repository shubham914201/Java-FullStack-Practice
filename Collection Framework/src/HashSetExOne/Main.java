package HashSetExOne;

import java.util.HashSet;
import java.util.Iterator;

public class Main {
	
	   public static void main(String[] args) {
        HashSet<Mobile> hs=new HashSet<Mobile>();
        
               hs.add(new Mobile("oppo"," black",30000.0));
               hs.add(new Mobile("vivo"," blue",20000.0));
               hs.add(new Mobile("oneplus"," gray",42000.0));
               hs.add(new Mobile("sumsung"," black",50000.0));
               hs.add(new Mobile("oppo"," black",30000.0));
               hs.add(new Mobile("sumsung"," black",50000.0));
               
               Iterator<Mobile> itr= hs.iterator();
               
               while(itr.hasNext()) {
            	   System.out.println(itr.next());
               }
               
	   }
}
