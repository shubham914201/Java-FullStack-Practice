package com.rc.lambda;

import java.util.function.Consumer;

public class Demo1 {
   public static void main(String[] args) {
	Consumer<String> c=name-> System.out.println(name);
	
	c.accept("welcome");
}
}
