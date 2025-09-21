package com.dashboard.finalproblems;


class Student{
	public void finalize() {
		System.out.println("Student object removed");
	}
}
public class FinalizeOverride {

	public static void main(String[] args) {
		
		Student s=new Student();
		//whenever we dereferenced the student object then it is eligible for garbage collection
		s=null;
		System.out.println(s);
		// 2 ways to initiate Garbage Collector:
		System.gc();//1
		Runtime.getRuntime().gc();//2
		
		
	}

}
