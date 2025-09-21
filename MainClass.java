package com.dashboard.finalproblems;

class A{
	
  public void hai() {
	  System.out.println("final class can extend this class");
  }
}
// the final class can inherit other classes
final class B extends A{
	
}
//final class is the last subclass it can not inherited
//class c extends B{
//	
//}
public class MainClass {

	public static void main(String[] args) {
		B b=new B();
		b.hai();
		
	}

}
