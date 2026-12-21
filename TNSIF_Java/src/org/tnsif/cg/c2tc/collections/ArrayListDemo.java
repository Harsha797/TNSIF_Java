package org.tnsif.cg.c2tc.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayListDemo {
	public static void main(String[] args) {
	
		List<String> students=new ArrayList<String>();
		students.add("Ravi");
		students.add("Priya");
		students.add("Mohan");
		students.add("Tejas");
		students.add(1, "Anitha");
		System.out.println("List"+students);
		System.out.println("Index 2:"+students.get(2));
		students.set(2, "Pavan");
		students.remove("Tejas");
		System.out.println("updates list :"+students);
		System.out.println("Has anitha  "+students.contains("Anitha"));
		System.out.println("size "+students.size());
		Collections.sort(students);
		System.out.println("sorted list :"+students);
		
	}
}
