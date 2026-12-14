package strings;
import java.util.Scanner;

public class StringMethods {
  public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	
//	System.out.println("Enter first name: ");
//	String firstName=sc.nextLine();
//	System.out.println("Enter last name: ");
//	String lastName=sc.next();
//	
//	System.out.println(firstName+" "+lastName);
	
	// uppper case
	String name=" AnUj123 ";
	System.out.println(name.toUpperCase());
	
	// lower case
	System.out.println(name.toLowerCase());
	//trim()
	System.out.println(name.trim());
	//startsWith()
	System.out.println("carpet".startsWith("cart"));
	//endsWith()
	System.out.println("carpet".endsWith("pet"));
	//equals()
	System.out.println("carpet".equals("carpet"));
	//charAt()
	char c="carpet".charAt(3);
	System.out.println(c);
	
/*	int age=123;
	String stringAge= String.valueOf(123);
	
	System.out.println(age+2);
	System.out.println(stringAge+2);
	
	
	String s="Java is a good programming.";
	String s1=s.replace("java","cpp");
	
	System.out.println(s);
	System.out.println(s1);
	
	System.out.println(s.contains("Programming"));
	
	String subStr=s.substring(2);
	System.out.println(subStr);
	
	String words[]=s.split("i");
	for(String word:words) {
		System.out.println(word);
	}*/
	
	String colors="blue is my favouroit color";
	char letters[]=colors.toCharArray();  
	
	for(char letter:letters) {
		System.out.println(letter);
	}
	
	String s=" ";
	
	if(s.isEmpty()) {
		System.out.println("empty");
	}else if(s.isBlank()) {
		System.out.println("blank");
	}
	
  }
}
