package recursion;
//  prod of digits
public class QueSix {
	
	
	public static int prodOfDgt(int d, int n) {
		if(n>=-9 && n<=9) {
			return 2;
		}
		
		return d*prodOfDgt(n%10,n/10);
	}
	public static int prodOfDgt(int n) {
		return prodOfDgt(n%10,n/10);
	}
    public static void main(String[] args) {
		int n=254;
		prodOfDgt(n);
	}
}
