package org.tnsif.cg.c2tc.userdefinedinput;

import java.util.Scanner;

public class ScannerCharDemo {
public static void main(String[] args) {
	
	
	Scanner input =new Scanner(System.in);
	System.out.println("Enter a String to read single character");
	char c=input.next().charAt(0);
	System.out.println("first charcter of the string is "+c);
	input.close();
	
}
}
