package org.tnsif.cg.c2tc.exceptionhandling;

public class ThrowDemo {
public static void main(String[] args) {
	 int age=20;
	 
	 
	 if (age<18) {
		throw new ArithmeticException("You Are not eligible");
	}
	 else {
		System.out.println("You are eligible");
	}
}
}
