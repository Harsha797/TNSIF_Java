package org.tnsif.cg.c2tc.userdefinedinput;

import java.util.Scanner;

public class ScannerAllTheMethodsDemo {
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter your name");
	String name=sc.nextLine();
	
	System.out.println("enter your age");
	int age=sc.nextInt();
	
	System.out.println("enter your Height");
	float height=sc.nextFloat();
	
	System.out.println("Are you Student");
	boolean isstudent=sc.nextBoolean();
	
	System.out.println("enter your Aadhar Number");
	long aadhar=sc.nextLong();
	sc.nextLine();
	
	System.out.println("enter your favourite teacher");
	String teacher=sc.nextLine();
	
	System.out.println("enter your Hobby");
	String hobby=sc.nextLine();
	
	
	System.out.println("enter your daily reading time in minutes");
	byte readingTime=sc.nextByte();
	
	System.out.println("enter your cgpa");
	double cgpa=sc.nextDouble();
	
	System.out.println("enter no of siblings");
	short siblings=sc.nextShort();
	
	
	
	System.out.println("Student information");
	System.out.println("Name  :"+name);
	System.out.println("Age  :"+age);
	System.out.println("Height  :"+height);
	System.out.println("isstudent  :"+isstudent);
	System.out.println("aadhar  :"+aadhar);
	System.out.println("Favorite Teacher :"+teacher);
	System.out.println("Hobby :"+hobby);
	System.out.println("Reading time :"+readingTime);
	System.out.println("cgpa  :"+cgpa);
	System.out.println("Siblings :"+siblings);
	
	
	
}
}
