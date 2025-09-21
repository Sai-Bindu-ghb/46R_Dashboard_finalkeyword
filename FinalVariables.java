package com.dashboard.finalproblems;

public class FinalVariables {

	// Initializing static variables:
	// 1.At the time of declaration
	final static int a = 10;
	// 2. At static block
	final static int b;
	static {
		b = 20;
	}

	// 2. Initializing non static variables
	// 1.At the time of declaration
	final double d = 50.67;
	// 2.At non static block
	final float f;
	{
		f = 40.5f;
	}
	// 3.Constructor way of creating
	final int g;

	FinalVariables() {
		g = 10;
	}

	FinalVariables(int g) {
		this.g = g;
	}

	public static void main(String[] args) {

		// Initializing local variables:
		// 1.1.At the time of declaration
		final int c = 90;
		System.out.println("c value:" + c);
		// 2.Separate declaration and initialization
		final long l;
		l = 55;
		System.out.println("l value:" + l);

		// for static variables
		System.out.println("a value:" + a);
		System.out.println("b value:" + b);

		// for instance variables
		FinalVariables finalkeyword = new FinalVariables();
		System.out.println("Initilize variable with default consructor:" + finalkeyword.g);
		FinalVariables keyword = new FinalVariables(60);
		System.out.println("Initilize variable with parameterized consructor:" + keyword.g);

	}

}
