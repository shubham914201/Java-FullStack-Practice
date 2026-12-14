package com.rc.practice;

public sealed class QueSix permits Cat{

}

non-sealed class Cat extends QueSix{
	
}

class Dog extends Cat{
}
