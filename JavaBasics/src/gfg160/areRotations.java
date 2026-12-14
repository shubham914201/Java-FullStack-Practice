package gfg160;
import java.io.*;
import java.lang.*;
import java.util.*;
	class Solution {
	    // Function to check if two strings are rotations of each other or not.
	    public static boolean areRotations(String s1, String s2) {
	        // Your code here
	       char arr[]=s1.toCharArray();
	       char arrR[]=s1.toCharArray();
	       char arr1[]=s2.toCharArray();
	       int start=1;int end=arr.length-1; 
	        while(start<=end+1){
	              rotateLeft(arr,start);
	              String str=new String(arr);
	              String str1=new String(arr1);
	              if(str.equals(str1)){
	                  return true;
	              }
	              rotateRight(arrR,start);
	              String str2=new String(arrR);
	              String str3=new String(arr1);
	              if(str2.equals(str3)){
	                  return true;
	              }
	              start++;
	              
	          }
	          return false;
	    }
	    public static void rotateLeft(char arr[],int k){
	        int n = arr.length;
	        reverse(arr,0,n-1);
	        reverse(arr,0,k-1);
	        reverse(arr,k,n-1);
	    }
	    
	     public static void rotateRight(char arr[],int k){
	        int n = arr.length;
	        reverse(arr,0,k-1);
	        reverse(arr,k,n-1);
	        reverse(arr,0,n-1);
	    }
	    public static void reverse(char arr[],int start,int end){
	        while(start<end){
	            char temp=arr[start];
	            arr[start]=arr[end];
	            arr[end]=temp;
	            start++;
	            end--;
	        }
	        
	    }
	}
	
	public class areRotations {
		//{ Driver Code Starts
		    public static void main(String[] args) throws IOException {

		        // taking input using BufferedReader class
//		        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
//
//		        // taking total count of testcases
//		        int t = Integer.parseInt(br.readLine());
//		        while (t-- > 0) {
//		            // Reading the two Strings
//		            String s1 = br.readLine();
//		            String s2 = br.readLine();
		    	
		    	   Scanner sc=new Scanner(System.in);
		    	   String s1 = sc.nextLine();
	               String s2 = sc.nextLine();
		            // Creating an object of class Rotate
		            Solution obj = new Solution();

		            // calling areRotations method
		            // of class Rotate and printing
		            //"1" if it returns true
		            // else "0"
		            if (obj.areRotations(s1, s2)) {
		                System.out.println("true");
		            } else {
		                System.out.println("false");
		            }
		        }
		    }
		// } Driver Code Ends
