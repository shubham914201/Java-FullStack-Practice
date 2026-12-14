package FinalRevision2.O;
	import java.io.*;
	import java.math.*;
	import java.security.*;
	import java.text.*;
	import java.util.*;
	import java.util.concurrent.*;
	import java.util.function.*;
	import java.util.regex.*;
	import java.util.stream.*;
	import static java.util.stream.Collectors.joining;
	import static java.util.stream.Collectors.toList;

	class Result {

	    /*
	     * Complete the 'plusMinus' function below.
	     *
	     * The function accepts INTEGER_ARRAY arr as parameter.
	     */

	    public static void plusMinus(List<Integer> arr) {
	    // Write your code here
	    int cnt1=0,cnt2=0,cnt3=0;
	       for(int i=0;i<arr.size();i++){
	        if(arr.get(i)>0){
	            cnt1++;
	        }else if(arr.get(i)<0){
	            cnt2++;
	        }else{
	            cnt3++;
	        }
	       }
	       float res1=cnt1/arr.size();
	       float res2=cnt2/arr.size();
	       float res3=cnt3/arr.size();
	       System.out.print(arr.size()+" "+res1+" "+res2+" "+res3);
//	        System.out.print(String.format("%.6f",res1));
//	        System.out.print(String.format("%.6f",res2));
//	        System.out.print(String.format("%.6f",res3));
	    //    for(int i=0;i<arr.size();i++)
	    //    System.out.println(arr);
	    }

	}

	public class tq{
	    public static void main(String[] args) throws IOException {
	        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));

	        int n = Integer.parseInt(bufferedReader.readLine().trim());

	        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
	            .map(Integer::parseInt)
	            .collect(toList());

	        Result.plusMinus(arr);

	        bufferedReader.close();
	    }
	}
