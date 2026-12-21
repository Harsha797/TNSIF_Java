package org.tnsif.cg.c2tc.exceptionhandling;

public class StringIndexOutOfBoundExceptionDemo2 {
public static void main(String[] args) {
	String str="Hello";
	
	try {
		char ch=str.charAt(5);
		
		System.out.println(ch);
	} catch (Exception e) {
		System.out.println(e);
	}
}
}
