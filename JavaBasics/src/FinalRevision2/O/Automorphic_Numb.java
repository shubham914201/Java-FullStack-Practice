package FinalRevision2.O;

import java.util.Scanner;
public class Automorphic_Numb {
	public static boolean automorphicNumb(int n) {
		int sqr=n*n;
		while(n>0) {
			int r=n%10;
			int r1=sqr%10;
			if(r!=r1) {
				return false;
			}
			n=n/10;
			sqr=sqr/10;
		}
		return true;
	}
public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	int numb=sc.nextInt();
	System.out.println(automorphicNumb(numb));
}
}
