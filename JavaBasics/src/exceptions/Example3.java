package exceptions;
public class Example3 {
	    public static void main(String[] args) {
	        try {
	            int[] numbers = {1, 2, 3};
	            System.out.println(numbers[5]); // ArrayIndexOutOfBoundsException
	            int result = 10 / 0; // ArithmeticException
	        } catch (ArrayIndexOutOfBoundsException | ArithmeticException e) {
	            System.out.println("An error occurred: " + e.getMessage());
	            System.out.println(e);
	        }
	    }
	}
