package org.tnsif.cg.c2tc.markerinterface;

public class MarkerInterfaceDemo {

	
	public static void main(String[] args) {
		Registration s1=new Student(101, "Neha", 12000, "Python");
		Registration s2=new Student(102, "Sneha", 22000, "Java");
		
//		Object obj =new Object();
		if (s1 instanceof Registration) {
			
			System.out.println("Student is registered");
			
		}
		else {
			System.out.println("Student is not registered");
		}
	}
}
