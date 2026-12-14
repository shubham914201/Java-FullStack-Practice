package FinalRevision2.O;
import java.util.*;
public class SumOfNN {
	
	public static int sumOfNaturalNumb(int n) {
		int sum=0;
		sum=(n*(n+1)/2);
		return sum;
	}
public static void main(String[] args) {
	  Scanner sc=new Scanner(System.in);
	  System.out.println("Enter n: ");
	  int n=sc.nextInt();
	  
	  System.out.println("The sum of first "+n+" natural no is "+ sumOfNaturalNumb(n));
}
}
