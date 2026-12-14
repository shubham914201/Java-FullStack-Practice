package exceptions;
import java.util.*;
/*Three types of err
 * Syntax err
 * Logical err
 * Runtime err
 * */
public class TypeOfErr {
public static void main(String[] args) {
	//Wrt a prog to print the prime bw 1 to 10
	/* System.out.println(2);
	   for(int i=1;i<5;i++) {
		System.out.println(2*i+1);   // Logical err becoz it prints 3 5 7 9 .here 9 is not prime.
	}*/
	int k;
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter k: ");
	k=sc.nextInt();
	System.out.println("Integer part of 1000 divided by k is: "+1000/k);
}
}
//There is an arithmetic err when we divide 1000 by 0