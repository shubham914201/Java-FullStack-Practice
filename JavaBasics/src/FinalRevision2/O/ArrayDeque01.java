package FinalRevision2.O;

import java.util.ArrayDeque;

public class ArrayDeque01 {
public static void main(String[] args) {
	ArrayDeque<Integer> adq=new ArrayDeque<>();
	
	adq.offer(2);
	adq.offerFirst(1);
	adq.offerLast(3);
	adq.offer(4);
	
	System.out.println(adq);
	System.out.println(adq.peekFirst());
	System.out.println(adq.peekLast());
	
	System.out.println(adq.poll());
}
}
