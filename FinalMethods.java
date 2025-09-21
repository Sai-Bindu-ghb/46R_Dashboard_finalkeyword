package com.dashboard.finalproblems;

public class FinalMethods {
	final static void getSum(int a,int b){
		System.out.println("a + b = "+(a+b));
	}
	//final method overload possible
	final static void getSum(float a,int b){
		System.out.println("a + b = "+(a+b));
	}
//final method override not possible-----error
//	final static void getSum(int a,int b){
//		System.out.println("a + b = "+(a+b));
//	}
	final int getResult(int a,int b) {
		return a+b;
	}
	final float getResult(float a,int b) {
		return a+b;
	}
	public static void main(String[] args) {
		int a=10,b=30;
		float c=30.67f;
		getSum(a,b);
		getSum(c,b);
		
		FinalMethods fm=new FinalMethods();
		System.out.println(fm.getResult(a,b));
		System.out.println(fm.getResult(c,b));
	}

}
