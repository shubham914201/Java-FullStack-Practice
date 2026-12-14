package recursion;

public class QueFour {
	
	public static int getBiggest(int n, int big) {
		if(n==0) {
			return big;
		}
		
	    int d=n%10;
	    return getBiggest(n/10, d>big? d:big);
	}

	public static int getBiggest(int n) {
		
			return getBiggest(n/10,n%10);  // we can do like this also return getBiggest(n, -9);
	}
     public static void main(String[] args) {
		int big= getBiggest(384);
		
		System.out.println(big);
	}
}
