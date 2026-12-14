package exceptions;
public class Example2 {
	    public static void main(String[] args) {
	        try {
	            int result = 10 / 0; // Will throw ArithmeticException
	            System.out.println(result);
	        } catch (ArithmeticException e) {
	            System.out.println("Cannot divide by zero.");
	        }
	        try {
	        String text = null;
	        System.out.println(text.length()); // Will throw NullPointerException
	        }catch(NullPointerException e) {
	        	System.out.println("Length is null");
	        	System.out.println(e);
	        }
	    }
	}

