package collectionFrameworkk;
import java.util.Stack;
public class Stack1 {
public static void main(String[] args) {
	Stack<String> animals=new Stack<>();
	animals.push("Lion");
	animals.push("Horse");
	animals.push("Cat");
	animals.push("Dog");
	System.out.println("Stack: "+animals);
	System.out.println("Peek ele: "+animals.peek());
	System.out.println(animals.pop());
	System.out.println("Peek ele: "+animals.peek());
}
}
