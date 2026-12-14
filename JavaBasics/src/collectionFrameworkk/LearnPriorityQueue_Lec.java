package collectionFrameworkk;

import java.util.Comparator;
import java.util.PriorityQueue;
import java.util.Queue;

public class LearnPriorityQueue_Lec {        //Here min-heap is implementing
public static void main(String[] args) {
/*	Queue<Integer> pq=new PriorityQueue<>();
	pq.offer(40);
	pq.offer(12);
	pq.offer(24);
	pq.offer(36);
	
	System.out.println(pq);
	pq.poll();
	System.out.println(pq);
	System.out.println(pq.peek());*/
	
	
	
	
	Queue<Integer> pq=new PriorityQueue<>(Comparator.reverseOrder());  //  Here max-heap is implementing
	pq.offer(40);
	pq.offer(12);
	pq.offer(24);
	pq.offer(36);
	
	System.out.println(pq);
	pq.poll();
	System.out.println(pq);
	System.out.println(pq.peek());
}
}
