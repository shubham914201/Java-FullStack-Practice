package exceptions;
import java.util.Scanner;


public class Lec2 {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int arr[]=new int[3];
	arr[0]=100;
	arr[1]=200;
	arr[2]=300;
	System.out.println("Enter index: ");
	int idx=sc.nextInt();
	System.out.println("Enter the number by which you want ot divide: ");
	int numb=sc.nextInt();
	try {
		System.out.println("The value at array inx entered is: "+arr[idx]);
		System.out.println("The value of arr-val/number: "+arr[idx]/numb);
	}
	catch(ArithmeticException e) {
		System.out.println("Arith Exc");
		System.out.println(e);
	}
	catch(ArrayIndexOutOfBoundsException e) {
		System.out.println("ArrOutofBounds Exc");
		System.out.println(e);
	}
	catch(Exception e) {
		System.out.println("some exception occured");
		System.out.println(e);
	}
	
}
}
