package FinalRevision2.O;
public class CountCharacter {
public static void main(String[] args) {
	String str="Shubham Kumar";
	int cnt=0;
	for(int i=0;i<str.length();i++) {
		if(str.charAt(i)!=' ') {
			cnt++;
		}
		
	}
	System.out.println("The no of character is: "+cnt);
}
}
