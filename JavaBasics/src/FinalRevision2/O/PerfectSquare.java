package FinalRevision2.O;
import java.util.*;
public class PerfectSquare {
	public static boolean isPerfectSquare(int sq) {
		int i=0;
		while(i<sq) {
			if(i*i ==sq) {
				return true;
			}
			i++;
		}
		return false;
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number: ");
	int sq=sc.nextInt();
	System.out.println(isPerfectSquare(sq));
}
}
