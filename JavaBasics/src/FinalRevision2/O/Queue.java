package FinalRevision2.O;
public class Queue {
	     int[] arr;
	     int top; 
	     int max; 
	     int rear;
	     int front;

	 public Queue(int size) {
	        this.max= size;
	        this.arr= new int[max];
	        this.top = -1;
	        this.rear=-1;
	        this.front=-1;
	    }
	 
	  public void enqueue(int value) {
	        if (rear==max-1) {
	            System.out.println("Queue overflw " + value);
	        } else {
	            arr[++top] = value;
	            System.out.println(value);
	        }
	    }
public static void main(String[] args) {
	Queue que=new Queue(5);
	
}
}
