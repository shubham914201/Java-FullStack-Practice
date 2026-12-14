package com.rc.lambda;

import java.util.function.Function;

public class Functionpgm {
    public static void main(String[] args) {
		Function<Integer, Integer> p=n->n*n;
		System.out.println(p.apply(5));
		
		
	}
}
