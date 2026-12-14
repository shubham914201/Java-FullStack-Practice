package FinalRevision2.O;
import java.util.Iterator;
import java.util.Stack;
public class Stack_Lec {
public static void main(String[] args) {
	Stack<String> stack=new Stack<>();
	
	stack.push("Shubham Kumar");
	stack.push("Chandu Kumar");
	stack.push("Gulshan Kumar");
	
	System.out.println(stack);
	
/*	System.out.println(stack.peek());
	
	stack.pop();
	System.out.println(stack);*/
	
	Iterator<String> it=stack.iterator();
	while(it.hasNext()) {
		System.out.print(it.next()+" ");
	}
}
}
