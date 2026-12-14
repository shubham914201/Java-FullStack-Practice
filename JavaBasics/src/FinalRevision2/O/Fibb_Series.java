package FinalRevision2.O;
import java.util.*;
public class Fibb_Series {
	public static int fibo_Series(int cnt,int n1,int n2) {
		int n3=0;
		if(cnt>2) {
		n3=n1+n2;
		System.out.print(" "+n3);
		}else {
		      return 0;
		}
		return fibo_Series(cnt-1,n2,n3);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int cnt=sc.nextInt();
		int n1=0;
		int n2=1;
		System.out.print(n1+" "+n2);
		fibo_Series(cnt,n1,n2);
	}
}
