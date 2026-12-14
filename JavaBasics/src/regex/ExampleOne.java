package regex;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ExampleOne {
public static void main(String[] args) {
	Pattern pattern=Pattern.compile("a+b*");
	Matcher matcher=pattern.matcher("abb");
	
	boolean matches=matcher.matches();
	System.out.println("result: "+matches);
}
}
