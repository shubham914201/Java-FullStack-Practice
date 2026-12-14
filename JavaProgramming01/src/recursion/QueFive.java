package recursion;

public class QueFive {
	
	public static int sumDigits(int n) {
		if(n>=-9 && n<= 9) {
			return n%2;
		} 
		int d=n%2;
		return d%2 + sumDigits(n/10);
	}
    public static void main(String[] args) {
		int n=541;
		
		System.out.println(sumDigits(n));
	}
}
