package strings;
public class StringsBasics {
	 public static String storeVowels(String s) {
	        String s1=s.toLowerCase();
	        String str="";
	        // store vowel
	        for(int i=0;i<s1.length();i++){
	            char ch=s1.charAt(i);
	            if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'){
	                char c=s.charAt(i);
	                 str+=String.valueOf(c);
	            }
	        }
	        return str;
	 }
	 
	 public static char[] revVowels(String str) {
		 String str1=storeVowels(str);
		 char arr[]=str1.toCharArray();
         int start=0;int end=arr.length;
        while(start<end){
            char temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
        return arr;
	 }
	
public static void main(String[] args) {
	String name="Anuj";
	String samename="Anuj";
	String newName= new String("Anuj");
	
	System.out.println(name);
	System.out.println(newName);
	
	System.out.println("Anuj Kumar");
	
	if(name==samename) {
		System.out.println("Both are same");
	}
	
	if(name==newName) {
		System.out.println("Both are same");
	}else {
		System.out.println("Both are diff");
	}
	if(name.equals(newName)) {
		System.out.println("Both name and newname are same");
	}
	
	String str="Apple";
	char arr[]=str.toCharArray();
	arr[0]=arr[4];
	System.out.println(arr[0]);
	
	String result=new String(revVowels("IceCreAm"));
	System.out.println(revVowels(result));
	
}
}
