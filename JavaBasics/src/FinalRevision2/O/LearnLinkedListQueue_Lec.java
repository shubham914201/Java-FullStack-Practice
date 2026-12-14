package FinalRevision2.O;

import java.util.LinkedList;
import java.util.Queue;

public class LearnLinkedListQueue_Lec {
public static void main(String[] args) {
	// Implementatation of Queue using LinkedList
	Queue<Integer> queue=new LinkedList<>();
	queue.add(1);
	queue.add(2);
	queue.add(3);
	queue.add(4);
	queue.add(5);
	
	System.out.println(queue);
	System.out.println(queue.poll());
	System.out.println(queue.peek());
}
}
