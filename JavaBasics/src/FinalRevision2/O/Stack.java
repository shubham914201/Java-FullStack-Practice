package FinalRevision2.O;
public class Stack {
	     int[] arr;
	     int top; 
	     int max;  

	    public Stack(int size) {
	        this.max= size;
	        this.arr= new int[max];
	        this.top = -1;
	    }
	    public void push(int value) {
	        if (top==max-1) {
	            System.out.println("stack overflw " + value);
	        } else {
	            arr[++top] = value;
	            System.out.println(value);
	        }
	    }

	    
	    public int pop() {
	        if (top==-1) {
	            System.out.println("Stack underflw");
	            return -1;  
	        } else {
	            return arr[top--];
	        }
	    }

	    
	    public int peek() {
	        if (top==-1) {
	            System.out.println("Stk empty");
	            return -1;
	        } else {
	            return arr[top];
	        }
	    }

	    public void display() {
	        if (top==-1) {
	            System.out.println("empty");
	        } else {
	            System.out.print("Stk elements: ");
	            for (int i = 0; i <= top; i++) {
	                System.out.print(arr[i] + " ");
	            }
	            System.out.println();
	        }
	    }

	    public static void main(String[] args) {
	        Stack stk = new Stack(5);

	        stk.push(1);
	        stk.push(2);
	        stk.push(3);
	        stk.push(4);
	        stk.push(5);

	        stk.display();

	        System.out.println("Top ele:" + stk.peek());

	        stk.pop();
	        stk.display();

	        stk.pop();
	        stk.pop();
	        stk.pop(); 
	        
	        stk.display();
	    }
	}

