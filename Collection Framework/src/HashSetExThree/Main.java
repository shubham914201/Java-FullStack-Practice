package HashSetExThree;

import java.util.HashSet;
import java.util.Iterator;

public class Main {
      public static void main(String[] args) {
		HashSet<BookingApp> hs=new HashSet<BookingApp>();
		
		hs.add(new RedBus(30,25,"Non AC"));
		hs.add(new RedBus(40,20,"Non AC"));
		
		hs.add(new RedBus(30,25,"Non AC"));
		hs.add(new RedBus(40,20,"Non AC"));
		
		hs.add(new Irctc(40,501,"Non AC"));
		hs.add(new Irctc(40,502,"sleeper"));
		hs.add(new Irctc(40,503,"3rd ac"));
		
		hs.add(new Irctc(40,501,"Non AC"));
		hs.add(new Irctc(40,502,"sleeper"));
		hs.add(new Irctc(40,503,"3rd ac"));
		
		
		Iterator<BookingApp> itr=hs.iterator();
		
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
	}
}
