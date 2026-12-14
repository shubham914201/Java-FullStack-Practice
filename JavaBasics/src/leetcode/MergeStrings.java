package leetcode;
import java.util.*;
public class MergeStrings {
	public static String mergeAlternately(String word1, String word2) {
	       int l1=word1.length(); 
	       int l2=word2.length();
//	       int max=Math.min(l1,l2);
	       int i=0;
/*	       String merge="";
	       
	       while(i<max){
	           merge+=word1.charAt(i);
	           merge+=word2.charAt(i);
	           i++;
	       }
	       
	       merge+=word1.substring(i);
	       merge+=word2.substring(i); */
	       StringBuilder merge = new StringBuilder();
	       while(i<l1||i<l2){
	    	   if(i<l1) merge.append(word1.charAt(i));
	    	   if(i<l2) merge.append(word2.charAt(i));
	           i++;
	       }

	      

	       return merge.toString();
	    }
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		String w1=sc.nextLine();
		String w2=sc.nextLine();
		
		System.out.println(mergeAlternately(w1,w2));
	}
}
