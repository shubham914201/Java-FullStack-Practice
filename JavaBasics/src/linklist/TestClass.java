package linklist;
import java.io.*;
public class TestClass {
	
	    public static void main(String[] args) throws IOException {
	        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	        int T = Integer.parseInt(br.readLine().trim()); // Number of test cases
	        while (T-- > 0) {
	            int N = Integer.parseInt(br.readLine().trim());
	            System.out.println(Ambiguity(N));
	        }
	        br.close();
	    }

	    static int Ambiguity(int N) {
	        return 4 * ((N+1)/2); // Using long to prevent overflow
	    }
	}
