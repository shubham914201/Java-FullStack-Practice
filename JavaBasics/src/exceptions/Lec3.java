package exceptions;
import java.util.Scanner;
public class Lec3 {  //Nested try-catch block
public static void main(String[] args) {
	int marks[]=new int[3];
	marks[0]=7;
	marks[1]=56;
	marks[2]=6;
	Scanner sc=new Scanner(System.in);
	boolean flag=true;
	while(flag) {
		System.out.println("Enter the value of ind ");
		int idx=sc.nextInt();
		try {
			System.out.println("Welcome everyone");
			try {
				System.out.println(marks[idx]);
				flag=false;                              // Doubt --how this flag work
			}catch(ArrayIndexOutOfBoundsException e){
				System.out.println("this exc does not exist");
				System.out.println("Exc in level 2");
			}
		}catch(Exception e){
			System.out.println("Exc in level 2");
		}
	}
	System.out.println("Thanks for using this prog");
}
}
