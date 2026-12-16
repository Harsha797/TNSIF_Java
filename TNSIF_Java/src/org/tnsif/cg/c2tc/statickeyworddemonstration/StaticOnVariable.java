package org.tnsif.cg.c2tc.statickeyworddemonstration;

//college admission

class Student{
	
	static String collegeName="TNSIF";
	static int totalStudent=0;
	String name;
	public Student(String name) {
		
		this.name = name;
		
		totalStudent++;
	}
	
	void show() {
		System.out.println("Name :"+name+" "+"& College Name:"+collegeName);
	}
	
	
	
}



public class StaticOnVariable {

	
	public static void main(String[] args) {
		
		
		Student std1=new Student("Ravi");
		Student std2=new Student("Meena");
		
		std1.show();
		std2.show();
		System.out.println("Total Students : "+Student.totalStudent);
		
	}
}
