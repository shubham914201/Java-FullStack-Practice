package FinalRevision2.O;
public class StairCase {
	public static void main(String[] args) {
//		int n=6;int i=0;int j=0;
//		for(i=0;i<n-i;i++) {
//		    System.out.print(" ");
//		}
//		for(i=0;i<n;i++) {
////	    System.out.print(n-i);
//		System.out.print("#");
//		System.out.println();
//		}
//		for(int i=1;i<=6;i++) {
//			for(int j=1;j<=i;j++) {
//				System.out.print(j);
//			}
//			System.out.println();
//		}
		
		int n=6;int j=0;
		for(int i=1;i<=n;i++) {
			for(j=1;j<=n-i;j++) {
				System.out.print(" ");
			}
			for(j=1;j<=i;j++){
			System.out.print("#");
		}
		System.out.println();
	}
}
}
