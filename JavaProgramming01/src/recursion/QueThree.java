package recursion;

public class QueThree {
      public static int sumOfDigit(int n) {
    	  if(n>=-9 && n<=9) {
    		  return n; 
    	  }
    	  
    	  return n%10 + sumOfDigit(n/10);
      }
      
      public static void main(String[] args) {
		int n=384;
		
		System.out.println(sumOfDigit(n));
	}
}
