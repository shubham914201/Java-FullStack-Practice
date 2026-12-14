package com.rc.lambda;

import java.util.function.Supplier;

public class Supplierpgm {
    public static void main(String[] args) {
		Supplier<String > s=()->"welcome";
		System.out.println(s.get());
	}
}
