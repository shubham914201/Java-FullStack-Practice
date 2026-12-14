package FinalRevision2.O;
import java.util.*;
public class ArmStrongNumb {
	public static boolean armStrongNumb(int n){
		int cnt=0;double sum=0;int n1=n;int n3=n;
		while(n>0) {
				cnt++;
				n=n/10;
		}

		while(n1>0) {
			int rem=n1%10;
			sum+=Math.pow(rem,cnt);

			n1=n1/10;
		}
		if(sum==n3) {
			return true;
		}
		return false;
	}
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	int n=sc.nextInt();
	System.out.println(armStrongNumb(n));
}
}
