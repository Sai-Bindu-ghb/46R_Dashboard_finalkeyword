package com.dashboard.finalproblems;

class Employee{
	public void finalize() {
		System.out.println("Employee object removed");
		System.out.println("-------------------------");
	}
}
public class FinalizeMethod {

	public static void main(String[] args) {
		
		Employee e=new Employee();
		System.out.println(e);

		e=null;
	
		System.out.println("----------------------------");
		System.out.println(e);
		
		System.out.println("----------------------------");
		Employee e1=new Employee();
		Employee e2=new Employee();
		
		System.out.println(e1);
		System.out.println(e2);
		
		e1=e2;
		System.out.println("----------------------------");

		
		System.out.println(e1);
		System.out.println(e2);
		System.out.println("----------------------------");
		System.gc();
		//finally block
		try {
			System.out.println(6/0);
		}
		
		catch(Exception f) {
			System.out.println(f);
		}
		finally {
		//if we don't write this statement finally block is executed,Otherwise not
			System.exit(0);
			System.out.println("executed");
		}
		
		

	}

}
