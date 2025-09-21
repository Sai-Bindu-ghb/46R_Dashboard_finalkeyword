package com.dashboard.finalproblems;

public class FinallyBlock {

	public static void main(String[] args) {
		// Exception Occurs
		try {
			System.out.println(5 / 0);

		} 
		catch (Exception e) {
			System.out.println(e);
		} 
		finally {
			System.out.println("finally executed ");
		}
		System.out.println("-------------------------");
		// No Exception
		try {
			System.out.println("Result:" + 5 / 5);

		} catch (Exception e)
		{
			System.out.println(e);

		} 
		finally {
			System.out.println("finally executed ");
		}
	}

}
